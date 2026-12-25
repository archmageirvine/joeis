package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Factorial-scaled coefficients of A(x) = Sum_{k &gt;= 0} (c*A(x)^k+d)^k*x^k/k!.
 * @author Gregory Morse
 */
public class ImplicitFactorialPowerSum extends Sequence0 {
  private final int mC;
  private final int mD;
  private final List<Z[]> mBinomial = new ArrayList<>();
  private final List<Z> mValues = new ArrayList<>(List.of(Z.ONE));
  private final List<Row> mRows = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the unit-constant solution.
   * @param c scale of A(x)^k in each summand
   * @param d constant added in each summand
   */
  protected ImplicitFactorialPowerSum(final int c, final int d) {
    mC = c;
    mD = d;
  }

  private final class Row {
    private final int mK;
    private final List<Z> mInner = new ArrayList<>(List.of(Z.ONE));
    private final List<Z> mOuter = new ArrayList<>();

    private Row(final int k) {
      mK = k;
      mOuter.add(Z.valueOf(mC + (long) mD).pow(k));
    }

    private Z append() {
      final int j = mInner.size();
      final Z[] choose = mBinomial.get(j - 1);
      // For g=f^k, use f*g'=k*f'*g in the exponential basis.
      final Z[] weights = new Z[j];
      Z s = Z.ZERO;
      for (int i = 1; i <= j; ++i) {
        final Z w = choose[i - 1].multiply(mK).subtract(i == j ? Z.ZERO : choose[i]);
        weights[i - 1] = w;
        s = s.add(w.multiply(mValues.get(i)).multiply(mInner.get(j - i)));
      }
      mInner.add(s);
      s = Z.ZERO;
      for (int i = 1; i <= j; ++i) {
        s = s.add(weights[i - 1].multiply(mInner.get(i)).multiply(mOuter.get(j - i)));
      }
      final Z[] qr = s.multiply(mC).divideAndRemainder(mC + (long) mD);
      if (!qr[1].isZero()) {
        throw new ArithmeticException("Nonintegral exponential coefficient");
      }
      mOuter.add(qr[0]);
      return qr[0];
    }
  }

  @Override
  public Z next() {
    final Z[] choose = new Z[++mN + 1];
    choose[0] = Z.ONE;
    choose[mN] = Z.ONE;
    if (mN == 0) {
      mBinomial.add(choose);
      return Z.ONE;
    }
    final Z[] previous = mBinomial.get(mN - 1);
    for (int i = 1; i < mN; ++i) {
      choose[i] = previous[i - 1].add(previous[i]);
    }
    mBinomial.add(choose);
    final Row last = new Row(mN);
    Z total = last.mOuter.get(0);
    for (final Row row : mRows) {
      total = total.add(choose[row.mK].multiply(row.append()));
    }
    mRows.add(last);
    mValues.add(total);
    return total;
  }
}
