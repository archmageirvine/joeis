package irvine.oeis.a371;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SortedRows;

/**
 * A371590 Irregular table T(n, k), n &gt;= 0, k = 1..max(2, 2^n), read by rows; the n-th row lists the nonnegative numbers whose Zeckendorf-binary representation has n nonleading zeros.
 * @author Gregory Morse
 */
public class A371590 extends SortedRows {

  private final boolean mDual;

  protected A371590(final boolean dual) {
    super(0);
    mDual = dual;
  }

  /** Construct the sequence. */
  public A371590() {
    this(false);
  }

  private void generate(final List<Z> row, final int n, final Z word) {
    if (n == 0) {
      Z sum = Z.ZERO;
      for (int k = 0; k < word.bitLength(); ++k) {
        if (word.testBit(k)) {
          sum = sum.add(Functions.FIBONACCI.z(k + 2));
        }
      }
      row.add(sum);
      return;
    }
    // Append 0 or 01 in the ordinary representation, 1 or 10 in the dual.
    final Z next = word.multiply2().add(mDual ? 1 : 0);
    generate(row, n - 1, next);
    generate(row, n - 1, next.multiply2().add(mDual ? 0 : 1));
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    if (n == 0 && !mDual) {
      row.add(Z.ZERO);
    }
    generate(row, n, mDual ? Z.ZERO : Z.ONE);
  }
}
