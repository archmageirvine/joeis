package irvine.oeis.a119;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038547;

/**
 * A119265 Triangle read by rows, 1&lt;=k&lt;=n: T(n,k) = k-th divisor of the smallest odd number with exactly n divisors, A038547.
 * @author Gregory Morse
 */
public class A119265 extends Sequence1 {

  private final A038547 mSeq = new A038547();
  private Z[] mRow = new Z[0];
  private int mPos = 0;

  @Override
  public Z next() {
    if (mPos == mRow.length) {
      mRow = Jaguar.factor(mSeq.next()).divisorsSorted();
      mPos = 0;
    }
    return mRow[mPos++];
  }
}
