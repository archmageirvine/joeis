package irvine.oeis.a143;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A143951 Number of Dyck paths such that the area between the x-axis and the path is n.
 * @author Gregory Morse
 */
public class A143951 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();

  @Override
  public Z next() {
    // Charge both crossings of a strip to its up step.
    final int n = mRows.size();
    final Z[] row = new Z[Functions.SQRT.i(n) + 1];
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int h = row.length - 1; h > 0; --h) {
      sum = sum.add(mRows.get(n - 2 * h + 1)[h - 1]);
      row[h] = sum;
    }
    row[0] = sum;
    mRows.add(row);
    return sum;
  }
}
