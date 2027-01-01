package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378984 Squares in A378769.
 * @author Gregory Morse
 */
public class A378984 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    while (true) {
      final FactorSequence fs = Jaguar.factor(++mN);
      if (fs.omega() >= 3) {
        int repeated = 0;
        for (final Z p : fs.toZArray()) {
          if (fs.getExponent(p) > 1 && ++repeated == 2) {
            return Z.valueOf(mN).square();
          }
        }
      }
    }
  }
}
