package irvine.oeis.a050;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A050690 Composite numbers without 0 whose sum of digits and number of prime factors counted with multiplicity are equal.
 * @author Sean A. Irvine
 */
public class A050690 extends Sequence1 {

  private long mN = 11;

  @Override
  public Z next() {
    while (true) {
      if (Functions.BIG_OMEGA.l(++mN) == Functions.DIGIT_SUM.l(mN) && !String.valueOf(mN).contains("0")) {
        return Z.valueOf(mN);
      }
    }
  }
}
