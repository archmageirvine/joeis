package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A288773 a(n) is the largest of all positive integers whose partitions into consecutive parts can be totally represented in the first n rows of the table described in A286000.
 * @author Gregory Morse
 */
public class A288773 extends Sequence1 {

  private final Sequence mEnds = new A288529();
  private Z mEnd = mEnds.next();
  private long mN = 0;
  private long mComplete = 0;

  @Override
  public Z next() {
    ++mN;
    while (mEnd.compareTo(mN) <= 0) {
      ++mComplete;
      mEnd = mEnds.next();
    }
    return Z.valueOf(mComplete);
  }
}
