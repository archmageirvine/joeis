package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.q.Q;

/**
 * Decimal expansion of a positive standard normal quantile.
 * @author Gregory Morse
 */
public class NormalQuantileSequence extends DecimalExpansionSequence {

  private static final CR THREE_HALVES = CR.valueOf(new Q(3, 2));
  private static final CR SCALE = CR.TWO.divide(CR.PI).sqrt();
  private static final UnaryCrFunction INVERSE = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      final CR t = x.square().multiply(CR.HALF);
      // Twice the CDF minus one, written with Kummer's transformation
      // so the hypergeometric series has no alternating cancellation.
      return SCALE.multiply(x).multiply(t.negate().exp())
        .multiply(ComputableReals.SINGLETON.hypergeometric(CR.ONE, THREE_HALVES, t));
    }
  }.inverseMonotone(CR.ZERO, CR.FOUR);

  /**
   * Construct the expansion, for a probability in (1/2, 9999/10000].
   * @param offset sequence offset
   * @param numerator probability numerator
   * @param denominator probability denominator
   */
  public NormalQuantileSequence(final int offset, final int numerator, final int denominator) {
    super(offset, quantile(new Q(numerator, denominator)));
  }

  private static CR quantile(final Q p) {
    if (p.compareTo(Q.HALF) <= 0 || p.compareTo(new Q(9999, 10000)) > 0) {
      throw new IllegalArgumentException("Expected 1/2 < p <= 9999/10000");
    }
    return INVERSE.execute(CR.valueOf(p.multiply(2).subtract(Q.ONE)));
  }
}
