package irvine.oeis.a377;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377093 Irregular table read by rows; for any n &gt; 0, let u(n) be the least positive integer not among the first n-1 rows; the n-th row lists the u(n) least multiples of u(n) not yet in the sequence.
 * @author Gregory Morse
 */
public class A377093 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mStep = 1;
  private int mLeft = 0;
  private int mValue = 0;

  @Override
  public Z next() {
    if (mLeft == 0) {
      mStep = mUsed.nextClearBit(mStep);
      mLeft = mStep;
      mValue = 0;
    }
    do {
      mValue = Math.addExact(mValue, mStep);
    } while (mUsed.get(mValue));
    mUsed.set(mValue);
    --mLeft;
    return Z.valueOf(mValue);
  }
}
