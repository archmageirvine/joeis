package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A257120 Position of first occurrence of n in A256918.
 * @author Gregory Morse
 */
public class A257120 extends Sequence1 {

  /** Quantity to extract from the greedy sequence. */
  protected enum Position {
    /** First occurrence of the gcd. */
    FIRST,
    /** Occurrence of the term. */
    TERM,
    /** Second occurrence of the gcd. */
    SECOND,
    /** Gap between the two occurrences. */
    DISTANCE
  }

  private final Position mPosition;
  private A257218 mSeq;
  private long[] mFirst = {};
  private long[] mSecond = {};
  private int mN = 0;
  private long mIndex;

  protected A257120(final Position position) {
    mPosition = position;
  }

  /** Construct the sequence. */
  public A257120() {
    this(Position.FIRST);
  }

  @Override
  public Z next() {
    // Limit inverse storage to a prefix; the forward terms can be very large.
    if (++mN >= mFirst.length) {
      mFirst = new long[Math.max(256, 2 * mN)];
      mSecond = new long[mFirst.length];
      mSeq = new A257218();
      mIndex = 0;
    }
    final boolean first = mPosition == Position.FIRST || mPosition == Position.TERM;
    while ((first ? mFirst : mSecond)[mN] == 0) {
      final long t = mSeq.next().longValueExact();
      ++mIndex;
      final long v = mPosition == Position.TERM ? t : mSeq.gcd();
      if (v > 0 && v < mFirst.length) {
        final int i = (int) v;
        (mFirst[i] == 0 ? mFirst : mSecond)[i] = mPosition == Position.TERM ? mIndex : mIndex - 1;
      }
    }
    return Z.valueOf(first ? mFirst[mN] : mPosition == Position.SECOND ? mSecond[mN] : mSecond[mN] - mFirst[mN]);
  }
}
