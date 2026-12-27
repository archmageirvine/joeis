package irvine.oeis.a370;

import irvine.math.q.Q;
import irvine.oeis.triangle.RationalTriangle;

/**
 * A370705 Triangle read by rows: T(n, k) = numerator(CF(n, k)) where CF(n, k) = n! * [x^k] [t^n] (t/2 + sqrt(1 + (t/2)^2))^(2*x).
 * @author Gregory Morse
 */
public class A370705 extends RationalTriangle {

  @Override
  protected Q compute(final int n, final int k) {
    // The central factorial polynomial is (x^2 - (n-2)^2/4) times that for n-2.
    if (n == k) {
      return Q.ONE;
    }
    return get(n - 2, k - 2).subtract(get(n - 2, k).multiply((long) (n - 2) * (n - 2)).divide(4));
  }

  /** Construct the sequence. */
  public A370705() {
    super(0);
  }
}
