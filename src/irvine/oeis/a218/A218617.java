package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A218617 Positions in A213728 and A213729 where the next record length run starts.
 * @author Gregory Morse
 */
public class A218617 extends Sequence1 {

  private final Sequence mStarts = new A218784();
  private Z mStart = mStarts.next();
  private Z mRecord = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z start = mStart;
      mStart = mStarts.next();
      final Z length = mStart.subtract(start);
      if (length.compareTo(mRecord) > 0) {
        mRecord = length;
        return start;
      }
    }
  }
}
