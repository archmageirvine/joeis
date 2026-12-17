package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Diagonal coefficients of a family of Euler products.
 * @author Gregory Morse
 */
public class EulerProductDiagonal extends Sequence0 {

  /** Factor weights for the product at index n. */
  @FunctionalInterface
  protected interface Weight extends EulerProductArray.Weight { }

  private final Weight mWeight;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param weight contribution e*c^r for each factor (1-c*x^j)^(-e)
   */
  protected EulerProductDiagonal(final Weight weight) {
    mWeight = weight;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    // Only one coefficient is needed from each column. Do not retain earlier columns.
    return new EulerProductArray(0, (k, j, r) -> mWeight.weight(n, j, r)).matrixElement(n, 0);
  }
}
