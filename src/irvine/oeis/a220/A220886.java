package irvine.oeis.a220;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A220886 Irregular triangular array read by rows: T(n,k) is the number of inequivalent n X n {0,1} matrices modulo permutation of the rows, containing exactly k 1's; n&gt;=0, 0&lt;=k&lt;=n^2.
 * @author Gregory Morse
 */
public class A220886 extends Sequence0 {

  private final boolean mDistinct;
  private int mN = -1;
  private int mK = 0;
  private Z[] mRow = new Z[0];

  /**
   * Construct the counts for sets or multisets of binary rows.
   * @param distinct whether rows must be distinct
   */
  protected A220886(final boolean distinct) {
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A220886() {
    this(false);
  }

  private Z[] row(final int n) {
    final Z[] choices = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      choices[j] = Binomial.binomial(n, j);
    }
    // Newton identities with power sums (1+x^i)^n. Complementing the
    // bits gives the second half of each coefficient vector for free.
    final Z[][] t = new Z[n + 1][];
    t[0] = new Z[] {Z.ONE};
    for (int r = 1; r <= n; ++r) {
      final int degree = r * n;
      final Z[] u = new Z[degree + 1];
      Arrays.fill(u, Z.ZERO);
      for (int i = 1; i <= r; ++i) {
        final Z[] prev = t[r - i];
        for (int j = 0; j <= n && i * j <= degree / 2; ++j) {
          final Z c = mDistinct && (i & 1) == 0 ? choices[j].negate() : choices[j];
          for (int k = 0, h = i * j; k < prev.length && h <= degree / 2; ++k, ++h) {
            u[h] = u[h].add(c.multiply(prev[k]));
          }
        }
      }
      for (int k = 0; k <= degree / 2; ++k) {
        u[k] = u[k].divide(r);
        u[degree - k] = u[k];
      }
      t[r] = u;
    }
    return t[n];
  }

  @Override
  public Z next() {
    if (mK >= mRow.length - (mDistinct ? Math.max(0, mN - 1) : 0)) {
      mRow = row(++mN);
      mK = mDistinct ? Math.max(0, mN - 1) : 0;
    }
    return mRow[mK++];
  }
}
