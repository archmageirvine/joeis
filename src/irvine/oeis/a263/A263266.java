package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A263266 Inverse permutation to A263265: a(0) = 0; for n &gt;= 1, a(n) = A263259(n) + A263260(A155043(n)-1) - 1.
 * @author Gregory Morse
 */
public class A263266 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private final DirectSequence mSums = DirectSequence.create(0, new A263260());
  private final A263259 mRank = new A263259();
  private int mN = -1;

  @Override
  public Z next() {
    final Z rank = mRank.next();
    return ++mN == 0 ? Z.ZERO : mSums.a(mTree.depth(mN) - 1).add(rank).subtract(1);
  }
}
