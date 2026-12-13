package irvine.math;

import irvine.math.z.Z;

/**
 * Counts lambda terms with unit costs for abstraction and application.
 * @author Gregory Morse
 */
public final class LambdaTermCounts extends MemoryFunction2<Integer, Z> {

  /** Size of a variable in the de Bruijn representation. */
  public enum VariableSize {
    /** Each variable has size zero. */
    ZERO,
    /** Each variable has size one. */
    UNIT,
    /** The innermost variable has size one, increasing outwards. */
    INDEX
  }

  private final VariableSize mVariableSize;

  /**
   * Set the variable size convention.
   * @param variableSize the variable size convention
   */
  public LambdaTermCounts(final VariableSize variableSize) {
    mVariableSize = variableSize;
  }

  @Override
  protected Z compute(final Integer size, final Integer binders) {
    final Z variables;
    switch (mVariableSize) {
      case ZERO:
        variables = size == 0 ? Z.valueOf(binders) : Z.ZERO;
        break;
      case UNIT:
        variables = size == 1 ? Z.valueOf(binders) : Z.ZERO;
        break;
      default:
        variables = size > 0 && size <= binders ? Z.ONE : Z.ZERO;
        break;
    }
    if (size == 0) {
      return variables;
    }
    Z applications = Z.ZERO;
    final int sum = size - 1;
    for (int k = 0; k < sum - k; ++k) {
      applications = applications.add(get(k, binders).multiply(get(sum - k, binders)));
    }
    applications = applications.multiply2();
    if ((sum & 1) == 0) {
      applications = applications.add(get(sum / 2, binders).square());
    }
    return variables.add(get(size - 1, binders + 1)).add(applications);
  }
}
