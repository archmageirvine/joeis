package irvine.oeis.a379;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a003.A003714;
import irvine.oeis.triangle.SortedRows;

/**
 * A379261 Irregular triangle T(n, k), n &gt;= 0, k = 1..A379213(n), read by rows; the n-th row lists the nonnegative integers m such that A184615(m) = A003714(n).
 * @author Gregory Morse
 */
public class A379261 extends SortedRows {

  private final A003714 mFibbinary = new A003714();

  /** Construct the sequence. */
  public A379261() {
    super(0);
  }

  private void generate(final List<Z> row, final Z positive, final int bit, final Z value) {
    if (bit < 0) {
      row.add(value);
      return;
    }
    generate(row, positive, bit - 1, value);
    if (!positive.testBit(bit) && !positive.testBit(bit + 1) && (bit == 0 || !positive.testBit(bit - 1))) {
      generate(row, positive, bit - 2, value.subtract(Z.ONE.shiftLeft(bit)));
    }
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    final Z positive = mFibbinary.next();
    generate(row, positive, positive.bitLength() - 2, positive);
  }
}
