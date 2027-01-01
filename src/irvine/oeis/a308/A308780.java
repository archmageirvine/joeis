package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A308780 First element of the periodic part of the continued fraction expansion of sqrt(k), where the period is 2.
 * @author Gregory Morse
 */
public class A308780 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      final long[] period = SquareRootPeriod.terms(++mN).limit(3).toArray();
      if (period.length == 2) {
        return Z.valueOf(period[0]);
      }
    }
  }
}
