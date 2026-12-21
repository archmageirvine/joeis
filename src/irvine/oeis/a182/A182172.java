package irvine.oeis.a182;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001006;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A182172 Number A(n,k) of standard Young tableaux of n cells and height &lt;= k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A182172 extends UpperLeftTriangle {

  private final A001006 mMotzkin = new A001006();
  // Write Y_k for the column e.g.f. In (6)-(7) of Mishna, arXiv:1805.08130,
  // differentiation raises or lowers a Bessel matrix row or column by one.
  // Hence passing to successive derivatives of the first entry requires
  // only unit triangular basis changes. Jacobi's identity for the resulting
  // Hankel determinants gives Y_k Y_{k-4} = Y_{k-2} Y''_{k-2} - (Y'_{k-2})^2,
  // also with the odd family's common exp(x) factor. Each Y_k starts with 1.
  private final MemoryFunctionInt2<Z> mTable = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0 || k == 1) {
        return Z.ONE;
      }
      switch (k) {
        case 0:
          return Z.ZERO;
        case 2:
          return Binomial.binomial(n, n / 2);
        case 3:
          return mMotzkin.a(n);
        default:
          Z sum = Z.ZERO;
          for (int i = 0; i <= n; ++i) {
            Z term = get(i + 2, k - 2).multiply(get(n - i, k - 2))
              .subtract(get(i + 1, k - 2).multiply(get(n - i + 1, k - 2)));
            if (i > 0) {
              term = term.subtract(get(i, k - 4).multiply(get(n - i, k)));
            }
            sum = sum.add(term.multiply(Binomial.binomial(n, i)));
          }
          return sum;
      }
    }
  };

  /** Construct the sequence. */
  public A182172() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mTable.get(n, Math.min(n, k));
  }
}
