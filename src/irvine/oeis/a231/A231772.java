package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A231772 Smallest positive number which has exactly n primitive roots, or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A231772 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      // The first noncyclic unit group has no generator.
      long m = 1;
      while (Functions.CARMICHAEL_LAMBDA.z(m).equals(Functions.PHI.z(m))) {
        ++m;
      }
      return Z.valueOf(m);
    }
    // A cyclic unit group of order t has phi(t) generators.
    Z best = null;
    for (final Z t : InverseEuler.inversePhi(mN)) {
      for (final Z m : InverseEuler.inversePhi(t)) {
        if (best != null && m.compareTo(best) >= 0) {
          break;
        }
        if (Functions.CARMICHAEL_LAMBDA.z(m).equals(t)) {
          best = m;
          break;
        }
      }
    }
    return best == null ? Z.ZERO : best;
  }
}
