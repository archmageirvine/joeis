package irvine.oeis.a088;

import java.util.Collection;

import irvine.math.function.Functions;
import irvine.math.z.QuadraticCongruence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088063 a(1) = 1, a(n) = smallest square obtained by prefixing a multiple of n to a(n-1).
 * @author Sean A. Irvine
 */
public class A088063 extends Sequence1 {

  private Z mA = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final long d = Functions.DIGIT_LENGTH.l(mA);
      final Z s = mA.sqrt();
      final Z mod = Z.TEN.pow(d).multiply(mN);
      final Collection<Z> soln = QuadraticCongruence.solve(Z.ONE, s.multiply2(), Z.ZERO, mod);
      //System.out.println(soln);
      for (final Z r : soln) {
        if (!r.isZero()) {
          mA = s.add(r).square();
          break;
        }
      }
    }
    return mA;
  }
}
