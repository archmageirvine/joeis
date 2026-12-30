package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A178760 Number of tests performed to find the n-th term of the EKG sequence A064413.
 * @author Gregory Morse
 */
public class A178760 extends A064413 {

  @Override
  public Z next() {
    final Z t = super.next();
    if (t.compareTo(Z.TWO) <= 0) {
      return Z.ZERO;
    }
    // mSeen includes t but not 1, so subtract those entries at most t.
    return t.subtract(mSeen.stream().filter(k -> k.compareTo(t) <= 0).count());
  }
}
