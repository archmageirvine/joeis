package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.a135.A135902;

/**
 * A152400 Triangle T, read by rows, where column k of T = column 0 of matrix power T^(k+1) for k&gt;0, with column 0 of T = unsigned column 0 of T^-1 (shifted).
 * @author Gregory Morse
 */
public class A152400 extends A135902 {

  @Override
  protected Z first(final int n, final Z[] row) {
    // The inverse column begins with 1 followed by the negated first column.
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.add(row[j].multiply(get(j - 1, 0)));
    }
    return sum;
  }
}
