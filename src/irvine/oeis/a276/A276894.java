package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.SpanBlockCounts;

/**
 * A276894 Number of ordered set partitions of [n] such that for each block b the smallest integer interval containing b has at most four elements.
 * @author Gregory Morse
 */
public class A276894 extends Sequence0 {

  private final SpanBlockCounts mCounts = new SpanBlockCounts(true);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.atMost(++mN, 4);
  }
}
