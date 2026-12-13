package tech.jhipster.config.cache;

import java.io.Serializable;
import java.util.Arrays;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

/**
 * <p>PrefixedSimpleKey class.</p>
 */
public class PrefixedSimpleKey implements Serializable {

    private final String prefix;
    private final transient Object[] params;
    private final String methodName;
    private int hashCodeValue;

    /**
     * <p>Constructor for PrefixedSimpleKey.</p>
     *
     * @param prefix a {@link java.lang.String} object.
     * @param methodName a {@link java.lang.String} object.
     * @param elements a {@link java.lang.Object} object.
     */
    public PrefixedSimpleKey(String prefix, String methodName, Object... elements) {
        Assert.notNull(prefix, "Prefix must not be null");
        Assert.notNull(elements, "Elements must not be null");
        this.prefix = prefix;
        this.methodName = methodName;
        params = new Object[elements.length];
        System.arraycopy(elements, 0, params, 0, elements.length);

        hashCodeValue = prefix.hashCode();
        hashCodeValue = 31 * hashCodeValue + methodName.hashCode();
        hashCodeValue = 31 * hashCodeValue + Arrays.deepHashCode(params);
    }

    /** {@inheritDoc} */
    @Override
    public boolean equals(Object other) {
        return (
            this == other ||
            (other instanceof PrefixedSimpleKey prefixedSimpleKey &&
                prefix.equals(prefixedSimpleKey.prefix) &&
                methodName.equals(prefixedSimpleKey.methodName) &&
                Arrays.deepEquals(params, prefixedSimpleKey.params))
        );
    }

    /** {@inheritDoc} */
    @Override
    @SuppressWarnings("java:S9362") // hashCodeValue is computed in the constructor from the fields used by equals()
    public final int hashCode() {
        return hashCodeValue;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return prefix + " " + getClass().getSimpleName() + methodName + " [" + StringUtils.arrayToCommaDelimitedString(params) + "]";
    }
}
