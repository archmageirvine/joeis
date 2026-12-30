package irvine.oeis.a066;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066085 Orders of non-supersolvable groups.
 * @author Gregory Morse
 */
public class A066085 extends Sequence1 {

  private Z mN = Z.ZERO;

  /**
   * Test for a non-supersolvable group of order n using the Zhang-Fan criteria.
   * @param n order
   * @return true if such a group exists
   */
  protected static boolean isNonSupersolvableOrder(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    for (final Z q : primes) {
      final int e = fs.getExponent(q);
      if (e > 1) {
        final Z m = q.subtract(1);
        for (final Z p : primes) {
          if (!m.mod(p).isZero()) {
            Z t = q;
            for (int k = 2; k <= e; ++k) {
              t = t.multiply(q).mod(p);
              if (t.isOne()) {
                return true;
              }
            }
          } else if (p.compareTo(Z.valueOf(e)) <= 0) {
            if (fs.getExponent(p) > 2 || !m.mod(p.pow(fs.getExponent(p))).isZero()) {
              return true;
            }
            for (final Z r : primes) {
              if (r.subtract(1).mod(p).isZero() && m.mod(r).isZero()) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!isNonSupersolvableOrder(mN));
    return mN;
  }
}
