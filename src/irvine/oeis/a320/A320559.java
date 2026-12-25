package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.triangle.SpanBlockCounts;

/**
 * A320559 Number of set partitions of [n] such that for each block b the smallest integer interval containing b has at most nine elements and for at least one block c the smallest integer interval containing c has exactly nine elements.
 * @author Gregory Morse
 */
public class A320559 extends AbstractSequence {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(false);
  private int mN = 8;

  /** Construct the sequence. */
  public A320559() {
    super(9);
  }

  @Override
  public Z next() {
    return mCounts.atMost(++mN, 9).subtract(mCounts.atMost(mN, 8));
  }
}
