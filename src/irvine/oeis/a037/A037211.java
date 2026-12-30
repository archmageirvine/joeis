package irvine.oeis.a037;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A037211 Smallest natural number k such that periodic part of 1/sqrt(k) is n (or 0 if no such number exists).
 * @author Gregory Morse
 */
public class A037211 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  /**
   * Least denominator whose reciprocal repeats the given decimal block, up to rotation.
   * @param n block
   * @return denominator or zero if impossible
   */
  protected static Z denominator(final Z n) {
    final Z nines = Z.TEN.pow(n.toString().length()).subtract(1);
    final Z g = n.gcd(nines);
    final Z d = nines.divide(g);
    if (d.isOne()) {
      return Z.ONE;
    }
    final Set<Z> rotations = new HashSet<>();
    Z r = n.divide(g);
    while (rotations.add(r)) {
      r = r.multiply(10).mod(d);
    }
    // A minimal denominator cannot contain a factor 10. After shifting
    // past the preperiod of d*2^k or d*5^k, the numerator is 5^k or 2^k.
    Z best = null;
    for (final int b : new int[] {2, 5}) {
      Z k = d;
      r = Z.ONE;
      do {
        if (rotations.contains(r)) {
          best = k;
          break;
        }
        k = k.multiply(b);
        r = r.multiply(10 / b).mod(d);
      } while (!r.isOne() && (best == null || k.compareTo(best) < 0));
    }
    return best == null ? Z.ZERO : best;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return denominator(mN).square();
  }
}
