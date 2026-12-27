package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090556 Beginning with 1, a(n) = least number m &gt; a(n-1) such that phi(a(n-1)) divides phi(m).
 * @author Gregory Morse
 */
public class A090556 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mN.isZero()) {
      mN = Z.ONE;
    } else {
      final Z phi = Functions.PHI.z(mN);
      Z best = null;
      // Since phi(k) <= k, larger multiples cannot improve the current minimum.
      for (Z t = phi; best == null || t.compareTo(best) < 0; t = t.add(phi)) {
        final Z k = InverseEuler.inversePhi(t).higher(mN);
        if (k != null && (best == null || k.compareTo(best) < 0)) {
          best = k;
        }
      }
      mN = best;
    }
    return mN;
  }
}
