package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.triangle.SpanBlockCounts;

/**
 * A320560 Number of set partitions of [n] such that for each block b the smallest integer interval containing b has at most ten elements and for at least one block c the smallest integer interval containing c has exactly ten elements.
 * @author Gregory Morse
 */
public class A320560 extends AbstractSequence {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(false);
  private int mN = 9;

  /** Construct the sequence. */
  public A320560() {
    super(10);
  }

  @Override
  public Z next() {
    return mCounts.atMost(++mN, 10).subtract(mCounts.atMost(mN, 9));
  }
}
