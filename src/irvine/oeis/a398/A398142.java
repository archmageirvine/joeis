package irvine.oeis.a398;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A398142 Triangle T(n,k) read by rows: number of set partitions of [n] in which each distinct block size occurs exactly k times, n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A398142 extends Sequence0 {

  private final List<Sequence> mColumns = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
      if (mN > 0) {
        final int count = mN;
        mColumns.add(new LabelledMultiplicitySequence(count, false, (k, j) -> j == count).skip());
      }
    }
    if (mK == 0) {
      return mN == 0 ? Z.ONE : Z.ZERO;
    }
    return mN % mK == 0 ? mColumns.get(mK - 1).next() : Z.ZERO;
  }
}
