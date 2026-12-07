package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A152406 Triangle T, read by rows, where column k of T = column 0 of matrix power T^(k+1) for k&gt;0, with column 0 of T = column 1 of T^2 (shifted).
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
