package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402185 Number of Dyck paths of semilength n in which every positive level, up to and including the highest level, contains either one peak or one valley, while level 0 contains neither.
 * @author Gregory Morse
 */
public class A402185 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[Functions.SQRT.i(2L * n) + 2];
    Arrays.fill(row, Z.ZERO);
    if (n <= 1) {
      row[1] = Z.ONE;
    } else {
      for (int h = 1; h * (h + 1L) <= 2L * n; ++h) {
        final Z[] prev = mRows.get(n - h);
        row[h] = prev[h - 1].add(h + 1 < prev.length ? prev[h + 1] : Z.ZERO).multiply(h);
      }
    }
    mRows.add(row);
    return row[1];
  }
}
