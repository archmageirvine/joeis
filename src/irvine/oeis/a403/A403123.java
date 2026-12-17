package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001651;

/**
 * A403123 Numbers which are not divisible by 3 with a record number of divisors.
 * @author Sean A. Irvine
 */
public class A403123 extends Sequence1 {

  private final Sequence mA = new A001651();
  private Z mRecord = Z.NEG_ONE;

  @Override
  public Z next() {
    while (true) {
      final Z t = mA.next();
      final Z s = Functions.SIGMA0.z(t);
      if (s.compareTo(mRecord) > 0) {
        mRecord = s;
        return t;
      }
    }
  }
}

