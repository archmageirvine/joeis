package irvine.oeis.a210;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a005.A005132;

/**
 * A210612 Number of nonnegative integers smaller than the largest number of Recam\u00e1n's A005132 after the n-th stage that are not yet in Recam\u00e1n's sequence at that stage.
 * @author Gregory Morse
 */
public class A210612 extends AbstractSequence {

  private final A005132 mSeq = new A005132();
  private final BitSet mSeen = new BitSet();

  /**
   * Construct the sequence with the given offset.
   * @param offset sequence offset
   */
  protected A210612(final int offset) {
    super(offset);
    mSeen.set(mSeq.next().intValueExact());
  }

  /** Construct the sequence. */
  public A210612() {
    this(1);
  }

  /** Advance the walk by one step. */
  protected void advance() {
    mSeen.set(mSeq.next().intValueExact());
  }

  /**
   * Find the next gap.
   * @param start starting position
   * @return missing value or -1 at the end of the row
   */
  protected int missing(final int start) {
    final int t = mSeen.nextClearBit(start);
    return t < mSeen.length() ? t : -1;
  }

  @Override
  public Z next() {
    advance();
    return Z.valueOf(mSeen.length() - mSeen.cardinality());
  }
}
