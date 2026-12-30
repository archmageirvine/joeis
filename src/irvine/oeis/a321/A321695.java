package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A321695 For any sequence f of positive integers, let g(f) be the unique Golomb-like sequence with run lengths given by f and let k(f) be the unique Kolakoski-like sequence with run lengths given by f and initial term 1; this sequence is the unique sequence f satisfying f = g(k(f)).
 * @author Gregory Morse
 */
public class A321695 extends Sequence1 {

  private final boolean mGolomb;
  private final DynamicIntArray mG = new DynamicIntArray();
  private final DynamicIntArray mK = new DynamicIntArray();
  private int mGRun = 0;
  private int mKRun = 0;
  private int mGLeft = 0;
  private int mKLeft = 0;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param golomb select the increasing rather than alternating word
   */
  protected A321695(final boolean golomb) {
    mGolomb = golomb;
  }

  /** Construct the sequence. */
  public A321695() {
    this(true);
  }

  @Override
  public Z next() {
    // Each run consumes one letter of the other sequence. Both start with 1.
    if (mGLeft == 0) {
      mGLeft = mGRun == mN ? 1 + (mKRun & 1) : mK.get(mGRun);
      ++mGRun;
    }
    mG.set(mN, mGRun);
    if (mKLeft == 0) {
      mKLeft = mG.get(mKRun++);
    }
    mK.set(mN, 2 - (mKRun & 1));
    --mGLeft;
    --mKLeft;
    return Z.valueOf((mGolomb ? mG : mK).get(mN++));
  }
}
