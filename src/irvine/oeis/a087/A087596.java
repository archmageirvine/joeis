package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087596 Largest n-digit member of A087593. Define dd(k) = the number formed by concatenating the absolute difference of successive digits of k. Sequence contains largest n-digit prime p such that dd(p) is also prime.
 * @author Sean A. Irvine
 */
public class A087596 extends Sequence2 {

  private Z mA = Z.ONE;

  @Override
  public Z next() {
    mA = mA.multiply(10);
    Z p = mA.multiply(10);
    while (true) {
      p = Functions.PREV_PRIME.z(p);
      if (p.compareTo(mA) < 0) {
        return null; // sequence has no solution at this many digits
      }
      if (A087593.is(p)) {
        return p;
      }
    }
  }
}
