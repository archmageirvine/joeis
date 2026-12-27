package irvine.oeis.a178;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A178682 The number of functions f:{1,2,...,n}-&gt;{1,2,...,n} such that the number of elements that are mapped to m is divisible by m.
 * @author Gregory Morse
 */
public class A178682 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    final Z[] choose = new Z[n + 1];
    choose[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      choose[k] = choose[k - 1].multiply(n - k + 1).divide(k);
    }
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    for (int m = 1; m <= n; ++m) {
      // Choose the preimage of m; only images up to m-1 remain available.
      Z sum = row[m - 1];
      for (int k = m; k <= n; k += m) {
        sum = sum.add(choose[k].multiply(mRows.get(n - k)[Math.min(n - k, m - 1)]));
      }
      row[m] = sum;
    }
    mRows.add(row);
    return row[n];
  }
}
