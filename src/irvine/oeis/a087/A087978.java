package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087978 a(n) is the first term in a chain of at least n consecutive numbers, each having exactly m = 5 distinct prime factors.
 * @author Sean A. Irvine
 */
public class A087978 extends Sequence1 {

  private long mN = 0;
  private long mM = 2310;

  private boolean is(final long m) {
    for (long k = 0; k < mN; ++k) {
      if (Functions.OMEGA.i(m + k) != 5) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    ++mN;
    while (!is(mM)) {
      ++mM;
    }
    return Z.valueOf(mM);
  }
}

