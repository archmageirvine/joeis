package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A274190 Triangular array read by rows: g(n,k) = 1 for n &gt;= 0; g(n,k) = 0 if k &gt; n; g(n,k) = g(n-1,k-1) + g(n-1,2k) for n &gt; 0, k &gt; 1.
 * @author Gregory Morse
 */
public class A274190 extends Triangle {

  private final int mFactor;

  /** Construct the sequence. */
  public A274190() {
    this(2);
  }

  /**
   * Construct the triangle.
   * @param factor column multiplier
   */
  protected A274190(final int factor) {
    mFactor = factor;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, mFactor * k));
  }
}
