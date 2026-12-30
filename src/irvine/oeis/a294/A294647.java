package irvine.oeis.a294;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A294647 Differential variant of the Kolakoski sequence, with initial terms 1, 1.
 * @author Gregory Morse
 */
public class A294647 extends Sequence1 {

  private final ArrayList<Integer> mTerms = new ArrayList<>();
  private int mRun = 0;
  private int mRemaining = 0;
  private int mValue = 1;

  @Override
  public Z next() {
    if (!mTerms.isEmpty()) {
      if (mRemaining == 0) {
        mRemaining = mTerms.get(mRun++);
      }
      if ((mRun & 1) == 0) {
        mValue = 3 - mValue;
      }
      --mRemaining;
    }
    mTerms.add(mValue);
    return Z.valueOf(mValue);
  }
}
