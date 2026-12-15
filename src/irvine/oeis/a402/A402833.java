package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402833 allocated for \u017diga Pirc.
 * @author Sean A. Irvine
 */
public class A402833 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z[] qr = Integers.SINGLETON.sumdiv(mN, Functions.PRIME_PI::z).divideAndRemainder(Functions.PRIME_PI.z(mN));
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
