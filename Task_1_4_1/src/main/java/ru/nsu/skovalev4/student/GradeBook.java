package ru.nsu.skovalev4.student;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Stores a student's grades and checks academic eligibility.
 */
public class GradeBook {
    private final List<Discipline> disciplines;
    private final StudyForm form;
    private int lastCompletedSemester;
    private final int semesterCount;
    private Grade thesisGrade;

    /**
     * Creates an empty grade book at the start of the program.
     *
     * @param form student's form of study
     * @param semesterCount total number of semesters in the program
     */
    public GradeBook(StudyForm form, int semesterCount) {
        this.disciplines = new ArrayList<>();
        this.form = form;
        this.lastCompletedSemester = 0;
        this.semesterCount = semesterCount;
        this.thesisGrade = null;
    }

    /**
     * Adds a discipline to the grade book.
     *
     * @param discipline discipline to add
     * @throws IllegalArgumentException if the semester counts differ
     */
    public void addDiscipline(Discipline discipline) {
        if (discipline.getSemesterCount() != semesterCount) {
            throw new IllegalArgumentException(
                "Discipline and grade book semester counts must match");
        }

        disciplines.add(discipline);
    }

    /**
     * Calculates the average of all recorded numeric grades.
     *
     * @return average grade
     */
    public Double getAverageGrade() {

        OptionalDouble average = disciplines.stream()
            .flatMap(discipline -> IntStream.rangeClosed(1,
                discipline.getSemesterCount())
                .mapToObj(discipline::getResult))
            .filter(result -> result != null
                && result.grade().getValue() != null)
            .mapToInt(result -> result.grade().getValue())
            .average();

        if (average.isEmpty()) {
            return null;
        }
        return average.getAsDouble();
    }

    /**
     * Checks whether a paid student can transfer to a budget.
     *
     * @return true if the student has completed at least two semesters and has no
     *     satisfactory exam grades in the last two completed semesters
     */
    public boolean canTransferToBudget() {
        if (form == StudyForm.BUDGET || lastCompletedSemester <= 1) {
            return false;
        }

        return disciplines.stream()
            .flatMap(discipline -> Stream.of(
                discipline.getResult(lastCompletedSemester),
                discipline.getResult(lastCompletedSemester - 1)
            ))
            .filter(result -> result != null)
            .noneMatch(result -> result.type() == AssessmentType.EXAM
                && result.grade() == Grade.SATISFACTORY);
    }

    /**
     * Checks the honors diploma criteria using the latest numeric grade per discipline.
     *
     * @return true if at least 75% of those grades are excellent, none are satisfactory,
     *     and the thesis grade is either excellent or still pending
     */
    public boolean canGetHonorsDiploma() {

        if (thesisGrade != null && thesisGrade != Grade.EXCELLENT) {
            return false;
        }

        List<Grade> grades = disciplines.stream()
            .map(Discipline::getLatestResult)
            .filter(result -> result != null
                && result.grade().getValue() != null)
            .map(AssessmentResult::grade)
            .toList();

        if (grades.isEmpty()
            || grades.stream().anyMatch(grade -> grade == Grade.SATISFACTORY)) {
            return false;
        }

        long excellentCount = grades.stream()
            .filter(grade -> grade == Grade.EXCELLENT)
            .count();

        return (double) excellentCount / grades.size() >= 0.75;
    }

    /**
     * Checks the scholarship criterion using grades from the first unfinished semester.
     *
     * @return true if that semester has at least one numeric grade and all its numeric
     *     grades are excellent
     */
    public boolean canGetIncreasedScholarship() {
        if (lastCompletedSemester >= semesterCount) {
            return false;
        }

        List<AssessmentResult> results = disciplines.stream()
            .map(discipline -> discipline.getResult(lastCompletedSemester + 1))
            .filter(result -> result != null
            && result.grade().getValue() != null)
            .toList();

        return !results.isEmpty()
            && results.stream().allMatch(result -> result.grade() == Grade.EXCELLENT);
    }

    /**
     * Returns the student's form of study.
     *
     * @return student's form of study
     */
    public StudyForm getStudyForm() {
        return form;
    }

    /**
     * Marks the next semester as completed.
     *
     * @throws IllegalStateException if all semesters are already completed
     */
    public void completeSemester() {
        if (lastCompletedSemester >= semesterCount) {
            throw new IllegalStateException("Not enough semesters");
        }
        lastCompletedSemester++;
    }

    /**
     * Sets the grade for the thesis defense.
     *
     * @param grade thesis grade
     */
    public void setThesisGrade(Grade grade) {
        thesisGrade = grade;
    }
}
