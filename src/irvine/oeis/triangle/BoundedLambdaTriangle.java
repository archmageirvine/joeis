package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * An ordinary triangle with explicit coordinate bounds for direct access.
 * @author Gregory Morse
 */
public abstract class BoundedLambdaTriangle extends LambdaTriangle {

  /**
   * Construct a triangle with the specified corner.
   * @param offset flat sequence offset
   * @param rowShift first row index
   * @param colShift first column index
   * @param lambda expression for a valid coordinate
   */
  protected BoundedLambdaTriangle(final int offset, final int rowShift, final int colShift,
                                  final BiFunction<Integer, Integer, Z> lambda) {
    super(offset, rowShift, colShift, lambda);
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < mRowShift || k < mColShift || k - mColShift > n - mRowShift) {
      return Z.ZERO;
    }
    return triangleElement(Math.toIntExact(n), Math.toIntExact(k));
  }
}
