package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A154714 a(n) = w_n(2), Wainer's fast-growing hierarchy function applied to two.
 * @author Georg Fischer
 */
public class A154714 extends LambdaSequence {

  /** Construct the sequence. */
  public A154714() {
    super(0, n -> w(n, Z.TWO));
  }

  private static Z w(final long n, final Z x) {
    if (n == 0) {
      return x.add(1);
    }
    if (n == 1) {
      return x.multiply2();
    }
    if (n == 2) {
      return x.shiftLeft(x.longValueExact());
    }
    Z t = x;
    for (long k = x.longValueExact(); k > 0; --k) {
      t = w(n - 1, t);
    }
    return t;
  }
}
