package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A102767 Gap length between consecutive primes in A064413.
 * @author Gregory Morse
 */
public class A102767 extends A064413 {

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      super.next();
      super.next();
      mFirst = false;
    }
    long gap = 0;
    while (!super.next().isProbablePrime()) {
      ++gap;
    }
    return Z.valueOf(gap);
  }
}
