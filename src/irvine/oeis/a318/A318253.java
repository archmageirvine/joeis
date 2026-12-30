package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.a181.A181937;

/**
 * A318253 Coefficient of x of the OmegaPolynomials (A318146), T(n, k) = [x] P(n, k) with n&gt;=1 and k&gt;=0, square array read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A318253 extends A181937 {

  /** Construct the sequence. */
  public A318253() {
    super(1);
  }

  /**
   * Signed coefficient of x in the Omega polynomial.
   * @param m order
   * @param k index
   * @return generalized tangent number
   */
  public Z tangent(final int m, final int k) {
    if (k == 0 || (m == 1 && k > 1)) {
      return Z.ZERO;
    }
    final Z t = get(m, m * k - 1);
    return (k & 1) == 0 ? t.negate() : t;
  }

  @Override
  protected Z entry(final int n, final int k) {
    return tangent(n - k + 1, k);
  }
}
