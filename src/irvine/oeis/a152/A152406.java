package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A152406 Triangle whose column k is column 0 of its (k+1)-st power and whose first column is column 1 of its square.
 * @author Gregory Morse
 */
public class A152406 extends PowerColumnRecurrenceTriangle {

  @Override
  protected Z leadingTerm(final int n, final Z[] row) {
    Z sum = row[1];
    for (int k = 1; k < n; ++k) {
      sum = sum.add(row[k].multiply(get(k, 1)));
    }
    return sum;
  }
}
