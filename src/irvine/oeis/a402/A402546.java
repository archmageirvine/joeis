package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001651;

/**
 * A402546 a(n) = number of divisors of A403123(n).
 * @author Sean A. Irvine
 */
public class A402546 extends Sequence1 {

  private final Sequence mA = new A001651();
  private Z mRecord = Z.NEG_ONE;

  @Override
  public Z next() {
    while (true) {
      final Z t = mA.next();
      final Z s = Functions.SIGMA0.z(t);
      if (s.compareTo(mRecord) > 0) {
        mRecord = s;
        return s;
      }
    }
  }
}

