package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400036 Numerators of the partial numerators in the Stieltjes continued fraction expansion of 2F1(-1/2, -1/2; 1; x) - 1.
 * @author Sean A. Irvine
 */
public class A400036 extends Sequence1 {

  private final List<List<Q>> mRows = new ArrayList<>();
  private Q mC = new Q(Z.ONE, Z.FOUR);
  private int mN = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    if (mN < 0) {
      // Initial coefficient c(1) = 1/4
      final List<Q> row = new ArrayList<>();
      row.add(mC);
      mRows.add(row);
      mN = 0;
      return select(mC);
    }
    // Generate the next coefficient: c(n) = c(n-1) * (2n-3)^2 / (2n)^2.
    ++mN;
    final int n = mN + 1;
    final Z t = Z.valueOf(2L * n - 3);
    final Z d = Z.valueOf(2L * n);
    mC = mC.multiply(new Q(t.square(), d.square()));
    // Extend the first row
    mRows.get(0).add(mC);
    // Create the next row
    mRows.add(new ArrayList<>());
    for (int k = 0; k < mN; ++k) {
      final List<Q> row = mRows.get(k);
      final List<Q> nextRow = mRows.get(k + 1);
      final Q a = row.get(0);
      final int j = mN - k - 1;
      // r[j] = r[j+1]/a - sum(r[j-i]/a * nextRow[i]).
      Q value = row.get(j + 1).divide(a);
      for (int i = 0; i < j; ++i) {
        value = value.subtract(row.get(j - i).divide(a).multiply(nextRow.get(i)));
      }
      nextRow.add(value);
    }
    return select(mRows.get(mN).get(0));
  }
}
