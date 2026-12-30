package irvine.oeis.a357;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A357230 a(n) = coefficient of x^(2*n-1)/(2*n-1)! in the expansion of the odd function S(x) defined by: S(x) = Integral Product_{n&gt;=1} C(n,x)^(2*n-1) dx, where C(n,x) = (1 + S(x)^(2*n))^(1/(2*n)) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A357230 extends Sequence1 {

  private final Sequence mSeries;
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mInverse = new ArrayList<>();

  /**
   * Revert an odd exponential generating function.
   * @param series odd coefficients of the input F, starting with 1
   */
  protected A357230(final Sequence series) {
    mSeries = series;
  }

  /** Construct the sequence. */
  public A357230() {
    this(new A357229());
  }

  @Override
  public Z next() {
    final int r = mRows.size();
    final int n = 2 * r + 1;
    final Z[] row = new Z[r + 1];
    row[0] = mSeries.next();
    row[r] = Z.ONE;
    // Store n! [x^n] F^k/k! for odd k. Use F*(F^k)' = k*F'*F^k.
    final Z[] bin = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      bin[j] = Binomial.binomial(n, j);
    }
    for (int i = 1; i < r; ++i) {
      final int k = 2 * i + 1;
      Z sum = Z.ZERO;
      for (int h = 1; h <= r - i; ++h) {
        final Z w = bin[2 * h].multiply(k).subtract(bin[2 * h + 1]);
        sum = sum.add(w.multiply(mRows.get(h)[0]).multiply(mRows.get(r - h)[i]));
      }
      row[i] = sum.divide(n - k);
    }
    mRows.add(row);
    // The inverse composed with F is x.
    Z a = r == 0 ? Z.ONE : Z.ZERO;
    for (int i = 0; i < r; ++i) {
      a = a.subtract(row[i].multiply(mInverse.get(i)));
    }
    mInverse.add(a);
    return a;
  }
}
