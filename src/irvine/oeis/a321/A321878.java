package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.triangle.DirectArray;

/**
 * A321878 Number T(n,k) of partitions of n into colored blocks of equal parts, such that all colors from a set of size k are used and the colors are introduced in increasing order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A003056(n), read by rows.
 * from a set of size k are used and the colors are introduced in increasing order.
 * @author Gregory Morse
 */
public class A321878 extends AbstractSequence implements DirectArray {

  private Z[][] mCoeffs = new Z[0][];
  private Z[][] mWeights;
  private int mSize;
  private int mRow;
  private int mCol = -1;
  private final int mFixedColumn;

  /** Construct the sequence. */
  public A321878() {
    this(0, -1);
  }

  /**
   * Construct a fixed column.
   * @param offset first integer to partition
   * @param column number of colors
   */
  protected A321878(final int offset, final int column) {
    super(offset);
    mFixedColumn = column;
    mRow = column < 0 ? 0 : offset - 1;
  }

  private static int degree(final int n) {
    return (Functions.SQRT.i(8L * n + 1) - 1) / 2;
  }

  private static int triangular(final int n) {
    return (int) ((long) n * (n + 1) / 2);
  }

  private void ensure(final int n) {
    if (n < mSize) {
      return;
    }
    int size = Math.max(16, mSize);
    while (n >= size) {
      size = Math.multiplyExact(size, 2);
    }
    final int max = degree(size - 1);
    final Z[][] coeffs = new Z[max + 1][];
    final Z[][] weights = new Z[max + 1][];
    coeffs[0] = new Z[size];
    weights[0] = new Z[] {Z.ONE};
    for (int t = 0; t < size; ++t) {
      coeffs[0][t] = Functions.PARTITIONS.z(t);
    }
    // The palette polynomial is P(q) times product (1 + (k-1)*q^j).
    // Choosing j distinct sizes gives q^T(j) / product_(i<=j) (1-q^i).
    // Store the shifted coefficient rows after multiplying by P(q).
    for (int j = 1; j <= max; ++j) {
      final Z[] row = new Z[size - triangular(j)];
      for (int t = 0; t < row.length; ++t) {
        row[t] = t < j ? coeffs[j - 1][t] : coeffs[j - 1][t].add(row[t - j]);
      }
      coeffs[j] = row;
      // The k-th forward difference of (x-1)^j at zero, divided by k!,
      // counts the contribution with exactly k canonical colors.
      final Z[] w = new Z[j + 1];
      w[0] = weights[j - 1][0].negate();
      for (int k = 1; k < j; ++k) {
        w[k] = weights[j - 1][k - 1].add(weights[j - 1][k].multiply(k - 1));
      }
      w[j] = Z.ONE;
      weights[j] = w;
    }
    mCoeffs = coeffs;
    mWeights = weights;
    mSize = size;
  }

  /**
   * Count partitions with a labeled palette, not necessarily using every color.
   * @param n integer to partition
   * @param k palette size
   * @return the number of colored partitions
   */
  public Z labeled(final int n, final long k) {
    ensure(n);
    Z result = Z.ZERO;
    for (int j = degree(n); j >= 0; --j) {
      result = result.multiply(k - 1).add(mCoeffs[j][n - triangular(j)]);
    }
    return result;
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < 0 || k < 0) {
      return Z.ZERO;
    }
    final int nn = Math.toIntExact(n);
    final int max = degree(nn);
    if (k > max) {
      return Z.ZERO;
    }
    ensure(nn);
    final int kk = (int) k;
    Z count = Z.ZERO;
    for (int j = kk; j <= max; ++j) {
      count = count.add(mCoeffs[j][nn - triangular(j)].multiply(mWeights[j][kk]));
    }
    return count;
  }

  @Override
  public Z next() {
    if (mFixedColumn >= 0) {
      return a(++mRow, mFixedColumn);
    }
    if (++mCol > degree(mRow)) {
      ++mRow;
      mCol = 0;
    }
    return a(mRow, mCol);
  }
}
