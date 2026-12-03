package irvine.oeis.a388;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A388984 Even numbers of the form p*m^2 with p prime, excluding prime powers.
 * @author Gregory Morse
 */
public class A388984 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(2);
      final FactorSequence fs = Jaguar.factor(mN);
      if (fs.omega() > 1) {
        int odd = 0;
        for (final Z p : fs.toZArray()) {
          odd += fs.getExponent(p) & 1;
        }
        if (odd == 1) {
          return mN;
        }
      }
    }
  }
}
