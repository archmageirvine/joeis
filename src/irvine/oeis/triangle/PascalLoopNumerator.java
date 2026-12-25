package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Pascal characteristic-polynomial formula for the loop model numerators.
 * @author Gregory Morse
 */
public class PascalLoopNumerator extends AbstractSequence {

  private static final MemoryFunction1<Z[]> COEFFICIENTS = new MemoryFunction1<>() {
    @Override
    protected Z[] compute(final int n) {
      final Z[][] a = new Z[n][n];
      Z[][] b = new Z[n][n];
      for (int i = 0; i < n; ++i) {
        for (int j = 0; j < n; ++j) {
          a[i][j] = Binomial.binomial(i + j, i);
          b[i][j] = i == j ? Z.ONE : Z.ZERO;
        }
      }
      final Z[] row = new Z[n / 2 + 1];
      row[0] = Z.ONE;
      // If L is the lower Pascal matrix and D is the alternating sign
      // diagonal, L^-1 = D L D. Thus (L L^T)^-1 is similar to L^T L,
      // hence to L L^T. The absolute coefficients are reciprocal, so
      // the leading half also gives the required trailing half.
      for (int k = 1; k < row.length; ++k) {
        final Z[][] product = new Z[n][n];
        Z trace = Z.ZERO;
        // The Faddeev-LeVerrier iterates are polynomials in a.
        // Their products with a are symmetric; compute only half.
        for (int i = 0; i < n; ++i) {
          for (int j = i; j < n; ++j) {
            Z value = Z.ZERO;
            for (int t = 0; t < n; ++t) {
              value = value.add(a[i][t].multiply(b[t][j]));
            }
            product[i][j] = value;
            product[j][i] = value;
          }
          trace = trace.add(product[i][i]);
        }
        final Z coefficient = trace.negate().divide(k);
        row[k] = coefficient.abs();
        for (int i = 0; i < n; ++i) {
          product[i][i] = product[i][i].add(coefficient);
        }
        b = product;
      }
      return row;
    }
  };

  private final int mLoops;
  private int mN;

  /**
   * Construct the numerators for a fixed number of surrounding loops.
   * @param offset first cylinder width
   * @param loops number of loops
   */
  protected PascalLoopNumerator(final int offset, final int loops) {
    super(offset);
    mN = offset - 1;
    mLoops = loops;
  }

  @Override
  public Z next() {
    final Z[] row = COEFFICIENTS.get(++mN);
    final int k = mN / 2 - mLoops;
    final boolean even = (mN & 1) == 0;
    Z total = Z.ZERO;
    for (int r = 0; 2 * r <= k; ++r) {
      final int j = k - 2 * r;
      final Z binomial = Binomial.binomial(mLoops + r, r);
      Z term = row[j].multiply(binomial);
      if (even && r != 0) {
        term = term.multiply(mLoops + 2L * r).divide(mLoops + r);
      } else if (!even && j > 0) {
        term = term.subtract(row[j - 1].multiply(binomial));
      }
      total = (r & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    return total;
  }
}
