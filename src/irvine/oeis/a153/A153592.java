package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A153592 Triangle read by rows: T(n,k) = T(n-1,k-1) +T(n-1,k) +n*(n-1)*T(n-2,k-1) for n&gt;4 and 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A153592 extends Triangle {

  /** Construct the sequence. */
  public A153592() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 1) {
      return Z.THREE;
    }
    if (k == 0 || k == n) {
      return Z.TWO;
    }
    if (n <= 3) {
      return Z.valueOf(n == 2 ? 20 : 58);
    }
    return get(n - 1, k - 1).add(get(n - 1, k)).add(get(n - 2, k - 1).multiply(n).multiply(n + 1));
  }
}
