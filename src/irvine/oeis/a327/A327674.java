package irvine.oeis.a327;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A327674 Number of colored compositions of n using all colors of an n-set such that the color patterns for parts i are sorted and have i (distinct) colors (in arbitrary order).
 * @author Gregory Morse
 */
public class A327674 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mBinomialSquares = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>(List.of(Z.ZERO));
  private int mN = -1;

  private void extend(final int n) {
    final Z[] squares = new Z[n + 1];
    Z binomial = Z.ONE;
    for (int j = 0; j <= n; ++j) {
      squares[j] = binomial.square();
      binomial = binomial.multiply(n - j).divide(j + 1);
    }
    mBinomialSquares.add(squares);
    if (n == 0) {
      mRows.add(new Z[] {Z.ONE});
      return;
    }
    // Scaled logarithmic derivative of F(z) = sum(z^r/(r!)^2).
    Z log = Z.valueOf(n);
    for (int r = 1; r < n; ++r) {
      log = log.subtract(squares[r].multiply(mLog.get(r)));
    }
    mLog.add(log);
    // Differentiate the product of F(x^s*y) over all positive s.
    // Column k is scaled by (k!)^2, so the recurrence is integral.
    final Z[] row = new Z[n + 1];
    for (int r = 1; r <= n; ++r) {
      for (int s = 1; s <= n / r; ++s) {
        final Z factor = mLog.get(r).multiply(s);
        final Z[] old = mRows.get(n - r * s);
        for (int l = 0; l < old.length; ++l) {
          if (old[l] != null) {
            final int k = l + r;
            final Z term = old[l].multiply(mBinomialSquares.get(k)[r]).multiply(factor);
            row[k] = row[k] == null ? term : row[k].add(term);
          }
        }
      }
    }
    for (int k = 1; k <= n; ++k) {
      row[k] = row[k].divide(n);
    }
    mRows.add(row);
  }

  @Override
  public Z next() {
    extend(++mN);
    if (mN == 0) {
      return Z.ONE;
    }
    // There are n! ways to assign the distinct colors to the words.
    // One factor of each multiplicity factorial orders equal lengths,
    // and the other accounts for indistinguishable length slots.
    final Z[] row = mRows.get(mN);
    Z scale = Functions.FACTORIAL.z(mN);
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      scale = scale.divide(k);
      sum = sum.add(row[k].multiply(scale));
    }
    return sum;
  }
}
