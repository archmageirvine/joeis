package irvine.oeis.a127;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A127749 Inverse of number triangle A(n,k) = 1/(2n+1) if k &lt;= n &lt;= 2k, 0 otherwise.
 * @author Gregory Morse
 */
public class A127749 extends Triangle {

  private final IntFunction<Z> mWeight;

  protected A127749(final IntFunction<Z> weight) {
    mWeight = weight;
    hasRAM(false);
  }

  /** Construct the sequence. */
  public A127749() {
    this(n -> Z.valueOf(2L * n + 1));
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return mWeight.apply(n);
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(k, (n + 1) / 2); j < n; ++j) {
      sum = sum.subtract(get(j, k));
    }
    return sum;
  }
}
