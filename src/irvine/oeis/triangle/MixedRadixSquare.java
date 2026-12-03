package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * A square array that supports direct access on both sides of the diagonal.
 * @author Gregory Morse
 */
public class MixedRadixSquare extends LambdaArray {

  private final BiFunction<Long, Long, Z> mFunction;

  /**
   * Construct the array with both coordinates starting at zero.
   * @param direction antidiagonal direction
   * @param function formula at a pair of coordinates
   */
  protected MixedRadixSquare(final int direction, final BiFunction<Long, Long, Z> function) {
    super(0, 0, 0, direction, (n, k) -> function.apply(n.longValue(), k.longValue()));
    mFunction = function;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : mFunction.apply(n, k);
  }
}
