package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a002.A002808;

/**
 * A403099 allocated for \u017diga Pirc.
 * @author Sean A. Irvine
 */
public class A403099 extends A002808 {

  @Override
  public Z next() {
    while (true) {
      final Z c = super.next();
      final Z[] qr = Integers.SINGLETON.sumdiv(c, Functions.PRIME_PI::z).divideAndRemainder(Functions.PRIME_PI.z(c));
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
