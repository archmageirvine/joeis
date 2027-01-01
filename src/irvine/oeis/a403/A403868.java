package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403868 Numbers m such that a circle of integer radius meets every side of a concentric regular polygon with m unit sides.
 * @author Sean A. Irvine
 */
public class A403868 extends Sequence1 {

  // After Daniel Hoyt

  private static final Z THIRTY_SIX = Z.valueOf(36);
  private static final Z TWELVE = Z.valueOf(12);

  /**
   * Compute F(m).
   * @param m argument
   * @return F(m)
   */
  private static Z f(final Z m) {
    Z s = Z.TEN.multiply(m);
    while (true) {
      final int n = s.bitLength();
      Z lo = Z.ZERO;
      Z hi = Z.valueOf(n + 1L).multiply(m).multiply(s);
      final Z ss = s.multiply(s);
      for (int k = n; k > 0; --k) {
        final Z km = Z.valueOf(k).multiply(m);
        final Z x = km.multiply(km).subtract(THIRTY_SIX).multiply(ss);
        final Z y = Z.valueOf(2L * k + 1).multiply(Z.THREE).multiply(m).multiply(s);
        // Simultaneous assignment, as in the Python original.
        final Z oldLo = lo;
        final Z oldHi = hi;
        lo = x.divide(y.add(Z.THREE.multiply(oldHi)));
        hi = x.divide(y.add(Z.THREE.multiply(oldLo))).add(Z.ONE);
      }

      final Z t = m.multiply(s).add(lo);
      final Z u = m.multiply(s).add(hi);
      final Z denominator = TWELVE.multiply(ss);
      final Z v = t.multiply(t).divide(denominator);
      final Z w = u.multiply(u).divide(denominator);

      if (v.equals(w)) {
        return v.add(Z.ONE);
      }
      s = ss;
    }
  }

  // Stern-Brocot bounds.
  private Z mA = Z.FIVE;
  private Z mB = Z.ONE;
  private Z mC = Z.ONE;
  private Z mD = Z.ZERO;

  // Current mediant.
  private Z mP = Z.SIX;
  private Z mQ = Z.ONE;

  // Current multiplier.
  private Z mJ = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      final Z jp = mJ.multiply(mP);
      final Z jq = mJ.multiply(mQ);
      final Z e = f(jp).subtract(Z.FOUR.multiply(jq.multiply(jq)));
      if (e.isZero()) {
        mJ = mJ.add(Z.ONE);
        return jp;
      }
      // Update the appropriate Stern-Brocot bound.
      if (e.signum() < 0) {
        mA = mP;
        mB = mQ;
      } else {
        mC = mP;
        mD = mQ;
      }
      mP = mA.add(mC);
      mQ = mB.add(mD);
      mJ = Z.ONE;
    }
  }
}
