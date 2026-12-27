package irvine.oeis.a055;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055877 Least increasing sequence with a(1) = 1 and Hankel transform {1,1,1,1,...}.
 * @author Gregory Morse
 */
public class A055877 extends Sequence1 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();

  protected Z even(final Z prev) {
    return prev.add(1);
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (mTerms.size() < 2 * n) {
      final Z value = even(mTerms.get(mTerms.size() - 1));
      mTerms.add(value);
      return value;
    }
    // Unit leading minors give a factorization H = L L^T with unit diagonal.
    // The known off-diagonal entries determine the new row of L.
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    Z value = Z.ONE;
    for (int j = 0; j < n; ++j) {
      final Z[] prev = mRows.get(j);
      Z t = mTerms.get(n + j);
      for (int i = 0; i < j; ++i) {
        t = t.subtract(prev[i].multiply(row[i]));
      }
      row[j] = t;
      value = value.add(t.square());
    }
    mRows.add(row);
    mTerms.add(value);
    return value;
  }
}
