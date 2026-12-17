package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SignedWindowSum.Score;

/**
 * Fixed-alphabet signed-window counts computed by meeting in the middle.
 * @author Gregory Morse
 */
public class SignedWindowColumn extends Sequence1 {

  private final int mLargest;
  private final Score mScore;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param largest largest permitted letter
   * @param score window score
   */
  public SignedWindowColumn(final int largest, final Score score) {
    mLargest = largest;
    mScore = score;
  }

  @Override
  public Z next() {
    ++mN;
    return new SignedWindowJoin(mN, mScore).count(mN, mLargest);
  }
}
