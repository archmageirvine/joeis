package irvine.oeis.a364;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A364303 Square array read by ascending antidiagonals: T(n,k) = [x^k] (1 - x)^(2*k) * Legendre_P(n*k, (1 + x)/(1 - x)) for n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A364303 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A364303() {
    this(false);
  }

  /**
   * Construct the array.
   * @param previous use the preceding Legendre polynomial
   */
  protected A364303(final boolean previous) {
    super(new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int k, final int n) {
        final long m = Math.max(0, (long) n * k - (previous ? 1 : 0));
        Z sum = Z.ZERO;
        for (int j = 0; j <= k && j <= m; ++j) {
          final Z term = Binomial.binomial(m, j).square().multiply(Binomial.binomial(2L * k - m, k - j));
          sum = sum.signedAdd(((k - j) & 1) == 0, term);
        }
        return sum;
      }
    });
  }
}
