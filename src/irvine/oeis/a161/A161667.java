package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A161667 Smallest of 5 consecutive composite numbers which sum up to prime.
 * @author Gregory Morse
 */
public class A161667 extends Sequence1 {

  private final FixedWindowSums mSums = new FixedWindowSums(new A002808(), 5);

  @Override
  public Z next() {
    while (!mSums.next().isProbablePrime()) {
      // Seek the next prime window sum.
    }
    return mSums.first();
  }
}
