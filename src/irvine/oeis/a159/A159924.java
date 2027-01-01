package irvine.oeis.a159;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A159924 Triangle read by rows: a(m,m) = 1, for all m. For n &lt; m, a(m,n) = a(m-1,n) + (sum of all terms in rows 1 through m-1).
 * @author Gregory Morse
 */
public class A159924 extends Sequence1 {

  private final List<Z> mRow = new ArrayList<>();
  private Z mTotal = Z.ZERO;
  private Z mSum = Z.ZERO;
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mTotal = mTotal.add(mSum);
      mSum = Z.ZERO;
      mRow.add(Z.ONE);
      mK = 0;
    }
    if (mK + 1 < mRow.size()) {
      mRow.set(mK, mRow.get(mK).add(mTotal));
    }
    final Z v = mRow.get(mK++);
    mSum = mSum.add(v);
    return v;
  }
}
