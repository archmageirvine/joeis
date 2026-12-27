package irvine.oeis.a075;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A075793 Primes p such that f_p(x)=(1296+432*x+108*x^2+24*x^3+5*x^4+x^5) mod p factors as product of 3 linear and one irreducible quadratic factor.
 * @author Sean A. Irvine
 */
public class A075793 extends Sequence1 {

  private final A000040 mSeq = new A000040();

  // Count linear factors with multiplicity by synthetic division modulo p.
  private boolean is(final Z p) {
    final Z[] c = {Z.valueOf(1296), Z.valueOf(432), Z.valueOf(108), Z.valueOf(24), Z.FIVE, Z.ONE};
    final Z[] quotient = new Z[c.length - 1];
    int degree = c.length - 1;
    for (Z x = Z.ZERO; x.compareTo(p) < 0; x = x.add(1)) {
      while (true) {
        quotient[degree - 1] = Z.ONE;
        for (int k = degree - 1; k > 0; --k) {
          quotient[k - 1] = c[k].add(quotient[k].multiply(x)).mod(p);
        }
        if (!c[0].add(quotient[0].multiply(x)).mod(p).isZero()) {
          break;
        }
        if (--degree < 2) {
          return false;
        }
        System.arraycopy(quotient, 0, c, 0, degree + 1);
      }
    }
    return degree == 2;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mSeq.next();
      if (is(p)) {
        return p;
      }
    }
  }
}
