package irvine.oeis.a047;

import java.util.Arrays;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionSequence;

/**
 * A047812 Parker's partition triangle T(n,k) read by rows (n &gt;= 1 and 0 &lt;= k &lt;= n-1).
 * @author Sean A. Irvine
 */
public class A047812 extends MemoryFunctionSequence<Integer, Polynomial<Z>> {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A047812(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A047812() {
    super(1);
  }

  private int mN = 0;
  private int mM = 0;

  @Override
  protected Polynomial<Z> compute(final Integer n) {
    // Gaussian binomial [2n choose n]_x, one factor (1-x^(n+k))/(1-x^k) at a time.
    final Z[] c = new Z[n * n + 1];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      for (int j = k * n; j >= n + k; --j) {
        c[j] = c[j].subtract(c[j - n - k]);
      }
      for (int j = k; j <= k * n; ++j) {
        c[j] = c[j].add(c[j - k]);
      }
    }
    return Polynomial.create(c);
  }

  @Override
  public Z next() {
    if (++mM >= mN) {
      ++mN;
      mM = 0;
    }
    return get(mN).coeff((long) mM * (mN + 1));
  }
}
