package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Triangles with entries binomial(n,k) times the source term at n-k.
 * @author Gregory Morse
 */
public class BinomialScaledTriangle extends Triangle {

  private final MemoryFunction1<Z> mCoefficients;

  /**
   * Choose the zeroth column.
   * @param source sequence with offset zero
   * @param alternating whether to negate the odd coefficients
   */
  protected BinomialScaledTriangle(final Sequence source, final boolean alternating) {
    mCoefficients = new MemoryFunction1<>() {
      @Override
      protected Z compute(final int n) {
        final Z term = source.next();
        return alternating && (n & 1) != 0 ? term.negate() : term;
      }
    };
  }

  @Override
  public Z compute(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(mCoefficients.get(n - k));
  }
}
