package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A014418 Representation of n in base of Catalan numbers (a classic greedy version).
 * @author Sean A. Irvine
 */
public class A014418 extends Sequence0 implements DirectSequence {

  private long mN = -1;

  protected Z append(final Z value, final Z digit) {
    return value.multiply(10).add(digit);
  }

  @Override
  public Z a(final Z n) {
    int k = 1;
    while (Functions.CATALAN.z(k + 1).compareTo(n) <= 0) {
      ++k;
    }
    Z t = n;
    Z res = Z.ZERO;
    while (k > 0) {
      final Z[] qr = t.divideAndRemainder(Functions.CATALAN.z(k--));
      res = append(res, qr[0]);
      t = qr[1];
    }
    return res;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
