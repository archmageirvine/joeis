package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A379666 Array read by antidiagonals downward where A(n,k) is the number of integer partitions of n with product k.
 * @author Gregory Morse
 */
public class A379666 extends Triangle {

  private final int mMin;
  private final boolean mTranspose;

  /**
   * Construct the array.
   * @param min minimum part
   * @param transpose interchange sum and product
   */
  protected A379666(final int min, final boolean transpose) {
    setOffset(transpose ? 0 : 1);
    mMin = min;
    mTranspose = transpose;
  }

  /** Construct the sequence. */
  public A379666() {
    this(1, false);
  }

  private Z count(final int n, final int product, final int min) {
    if (product == 1) {
      return n == 0 || mMin == 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = min; j <= n && j <= product; ++j) {
      if (product % j == 0) {
        sum = sum.add(count(n - j, product / j, j));
      }
    }
    return sum;
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Enumerate the factors greater than one; any remaining weight must be ones.
    final int weight = mTranspose ? n - k : k;
    return count(weight, n - weight + 1, 2);
  }
}
