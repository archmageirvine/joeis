package irvine.oeis.a385;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003056;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A385001 Irregular triangle read by rows: T(n,k) is the number of partitions of n with k designated summands, n &gt;= 0, 0 &lt;= k &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A385001 extends BaseTriangle {

  private static final A003056 WIDTH = new A003056();
  private final List<List<Z>> mColumns = new ArrayList<>();

  /** Construct the sequence. */
  public A385001() {
    super(0, 0, 0, n -> WIDTH.a(n).intValueExact() + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // By the Jacobi triple product, multiplying the bivariate series
    // prod(1 + y*q^i/(1-q^i)^2) by prod(1-q^i)^3 leaves only triangular powers.
    while (mColumns.size() <= k) {
      mColumns.add(new ArrayList<>());
    }
    final List<Z> column = mColumns.get(k);
    while (column.size() <= n) {
      final int r = column.size();
      Z sum = Z.ZERO;
      for (int j = 0; j * (j + 1L) / 2 <= r; ++j) {
        final int index = r - (int) (j * (j + 1L) / 2);
        if (index == 0 && j >= k) {
          final Z term = Functions.BINOMIAL.z(j + k, 2 * k).multiply(2L * j + 1).divide(2L * k + 1);
          sum = ((j - k) & 1) == 0 ? sum.add(term) : sum.subtract(term);
        }
        if (j > 0) {
          sum = sum.add(column.get(index).multiply((j & 1) == 1 ? 2L * j + 1 : -2L * j - 1));
        }
      }
      column.add(sum);
    }
    return column.get(n);
  }
}
