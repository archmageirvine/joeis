package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.SpanBlockCounts;

/**
 * A276893 Number of ordered set partitions of [n] such that for each block b the smallest integer interval containing b has at most three elements.
 * @author Gregory Morse
 */
public class A276893 extends Sequence0 {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(true);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.atMost(++mN, 3);
  }
}
