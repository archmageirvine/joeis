package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A263259 a(n) = number of integers k &lt;= n for which A155043(k) = A155043(n).
 * @author Gregory Morse
 */
public class A263259 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private final DynamicIntArray mCounts = new DynamicIntArray();
  private int mN = -1;

  @Override
  public Z next() {
    return Z.valueOf(mCounts.increment(mTree.depth(++mN)));
  }
}
