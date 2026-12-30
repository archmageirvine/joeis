package irvine.oeis.a302;

import java.util.BitSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302538 Number of partitions of n into two parts (p,q) with p &lt;= q such that p is squarefree and q is semiprime.
 * @author Gregory Morse
 */
public class A302538 extends Sequence1 {

  private final BitSet mSquareFree = new BitSet();
  private final BitSet mSemiprime = new BitSet();
  private int mN = 0;

  @Override
  public Z next() {
    mSquareFree.set(++mN, Predicates.SQUARE_FREE.is(mN));
    mSemiprime.set(mN, Predicates.SEMIPRIME.is(mN));
    int count = 0;
    for (int q = mSemiprime.nextSetBit((mN + 1) / 2); q >= 0; q = mSemiprime.nextSetBit(q + 1)) {
      if (mSquareFree.get(mN - q)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
