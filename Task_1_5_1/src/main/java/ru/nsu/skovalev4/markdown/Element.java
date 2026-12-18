package ru.nsu.skovalev4.markdown;

/**
 * Represents a Markdown element.
 */
public abstract class Element {

    /**
     * Creates a Markdown element.
     */
    public Element() {
    }

    /**
     * Returns the element in Markdown format.
     *
     * @return Markdown representation of the element
     */
    @Override
    public abstract String toString();

    /**
     * Returns the hash code of the element.
     *
     * @return hash code of the element
     */
    @Override
    public abstract int hashCode();

    /**
     * Compares the element with another object by type and content.
     *
     * @param obj object to compare with
     * @return true if the elements have the same type and content
     */
    @Override
    public abstract boolean equals(Object obj);

}
