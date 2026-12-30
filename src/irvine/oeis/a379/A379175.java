package irvine.oeis.a379;

import java.util.List;

import irvine.math.z.Z;

/**
 * A379175 Irregular triangle T(n, k), n &gt;= 0, k = 1..ceiling(2^(A007895(n)-1)); the n-th row lists the nonnegative integers m such that A184617(m) = A003714(n).
 * @author Gregory Morse
 */
public class A379175 extends A379147 {

  @Override
  protected void row(final int n, final List<Z> row) {
    super.row(n, row);
    row.removeIf(t -> t.signum() < 0);
  }
}
