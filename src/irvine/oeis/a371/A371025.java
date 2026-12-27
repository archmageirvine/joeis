package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A371025 Triangle read by rows: T(n, k) = 2^n*Sum_{j=0..k} (-1)^(k - j)*binomial(k, j)* Pochhammer(j/2, n).
 * @author Gregory Morse
 */
public class A371025 extends Triangle {

  private final int mStep;

  /** Construct the sequence. */
  public A371025() {
    this(2);
  }

  /**
   * Construct the differences of generalized rising factorials at zero.
   * @param step spacing of the factors
   */
  protected A371025(final int step) {
    mStep = step;
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Multiplication by x + step*(n-1) in the falling factorial basis.
    return n == 0 ? Z.ONE : get(n - 1, k).multiply(mStep * (n - 1L) + k)
      .add(get(n - 1, k - 1).multiply(k));
  }
}
