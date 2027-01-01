package irvine.oeis.a297;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A297628 Seidel's triangle generating A006846 read by rows, T(n,k) for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A297628 extends Sequence0 {

  private final List<Z> mRow = new ArrayList<>();
  private int mK;

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mRow.add(mRow.isEmpty() ? Z.ONE : Z.ZERO);
      for (int j = mRow.size() - 2; j > 0; --j) {
        mRow.set(j, mRow.get(j).add(mRow.get(j + 1)));
      }
      for (int j = 1; j < mRow.size(); ++j) {
        mRow.set(j, mRow.get(j).add(mRow.get(j - 1)));
      }
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
