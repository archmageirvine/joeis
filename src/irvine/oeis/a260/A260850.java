package irvine.oeis.a260;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A260850 Lexicographically earliest sequence such that for any n&gt;1, n=u*v, where u/v = a(n)/a(n-1) in reduced form.
 * @author Gregory Morse
 */
public class A260850 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 1) {
      final FactorSequence fs = Jaguar.factor(mN);
      for (final Z p : fs.toZArray()) {
        final Z q = p.pow(fs.getExponent(p));
        mA = mA.mod(q).isZero() ? mA.divide(q) : mA.multiply(q);
      }
    }
    return mA;
  }
}
