package irvine.oeis.a306;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A306297 Number T(n,k) of subsets of [n] with k binary carry-connected components; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= A029837(n+1), read by rows.
 * @author Gregory Morse
 */
public class A306297 extends Sequence0 {

  private final A306299 mCounter = new A306299();
  private final List<Z> mRow = new ArrayList<>();
  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A306297() {
    mRow.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mK = 0;
      final Z[] extra = mCounter.additions(++mN);
      if (mRow.size() == extra.length) {
        mRow.add(Z.ZERO);
      }
      for (int k = 0; k < extra.length; ++k) {
        mRow.set(k + 1, mRow.get(k + 1).add(extra[k]));
      }
    }
    return mRow.get(mK++);
  }
}
