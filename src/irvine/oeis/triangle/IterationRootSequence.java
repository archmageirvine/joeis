package irvine.oeis.triangle;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Coefficients of a series chosen by conditions on its iterates.
 * @author Gregory Morse
 */
public class IterationRootSequence extends LambdaSequence {

  private final IterationTransformTriangle mSource;

  /**
   * Construct the series.
   * @param chooser rule for selecting each coefficient after the initial 1
   */
  public IterationRootSequence(final IterationTransformTriangle.RootChooser chooser) {
    this(new IterationTransformTriangle(1, chooser));
  }

  private IterationRootSequence(final IterationTransformTriangle source) {
    super(1, source::rootCoefficient);
    mSource = source;
  }

  /**
   * Choose the coefficient making the corresponding iterate diagonal least positive or nonnegative.
   * @param positive require a positive residue rather than a nonnegative one
   * @return the rule, with the first two coefficients fixed at 1
   */
  protected static IterationTransformTriangle.RootChooser minimumDiagonal(final boolean positive) {
    return (n, iterate) -> {
      if (n == 2) {
        return Z.ONE;
      }
      final Z value = iterate.apply(n, n);
      final Z modulus = Z.valueOf(n);
      final Z residue = value.mod(modulus);
      return (positive && residue.isZero() ? modulus : residue).subtract(value).divide(modulus);
    };
  }

  /**
   * Get a diagonal of the iteration coefficients, indexed from exponent 1.
   * @param shift iteration count minus exponent
   * @return the diagonal
   */
  public Function<Long, Z> iterateDiagonal(final int shift) {
    return mSource.iterateDiagonal(shift);
  }
}
