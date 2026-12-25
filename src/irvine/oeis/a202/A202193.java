package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A202193 Triangle read by rows: T(n,m) = coefficient of x^n in expansion of (x/(1 - x - x^2 - x^3 - x^4))^m.
 * @author Gregory Morse
 */
public class A202193 extends Triangle {

  /** Construct the sequence. */
  public A202193() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 1, k).add(get(n - 1, k - 1)).add(get(n - 2, k)).add(get(n - 3, k)).add(get(n - 4, k));
  }
}
