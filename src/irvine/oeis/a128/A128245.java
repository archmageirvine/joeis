package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A128245 Smallest of three consecutive composite numbers whose sum is prime.
 * @author Gregory Morse
 */
public class A128245 extends Sequence1 {

  private final FixedWindowSums mSums = new FixedWindowSums(new A002808(), 3);

  @Override
  public Z next() {
    while (!mSums.next().isProbablePrime()) {
      // Seek the next prime window sum.
    }
    return mSums.first();
  }
}
