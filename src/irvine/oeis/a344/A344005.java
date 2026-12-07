package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A344005 a(n) = smallest positive m such that n divides the oblong number m*(m+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A344005 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  /**
   * Smallest positive index of an oblong number divisible by the modulus.
   * @param n positive modulus
   * @return the least positive solution
   */
  public static Z leastIndex(final Z n) {
    if (Z.ONE.equals(n)) {
      return Z.ONE;
    }
    final Z end = n.subtract(1);
    Z min = end;
    // Each prime power divides exactly one of m and m + 1.
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!Z.ONE.equals(d)) {
        final Z q = n.divide(d);
        if (d.compareTo(q) < 0 && Z.ONE.equals(d.gcd(q))) {
          // m = 0 (mod d) and m = -1 (mod q); swap the factors for end - m.
          final Z m = d.multiply(q.subtract(d.modInverse(q)));
          min = min.min(m).min(end.subtract(m));
        }
      }
    }
    return min;
  }

  @Override
  public Z a(final Z n) {
    return leastIndex(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
