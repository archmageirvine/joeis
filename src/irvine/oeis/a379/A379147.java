package irvine.oeis.a379;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a003.A003714;
import irvine.oeis.triangle.SortedRows;

/**
 * A379147 Irregular triangle T(n, k), n &gt;= 0, k = 1..2^A007895(n), read by rows; the n-th row lists the integers m such that A184617(abs(m)) = A003714(n).
 * @author Gregory Morse
 */
public class A379147 extends SortedRows {

  private final A003714 mFibbinary = new A003714();

  /** Construct the sequence. */
  public A379147() {
    super(0);
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    final Z z = mFibbinary.next();
    row.add(Z.ZERO);
    for (int k = 0; k < z.bitLength(); ++k) {
      if (z.testBit(k)) {
        final Z bit = Z.ONE.shiftLeft(k);
        for (int j = row.size() - 1; j >= 0; --j) {
          final Z v = row.get(j);
          row.set(j, v.add(bit));
          row.add(v.subtract(bit));
        }
      }
    }
  }
}
