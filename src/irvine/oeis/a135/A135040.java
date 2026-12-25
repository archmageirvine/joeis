package irvine.oeis.a135;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A135040 Decimal expansion of the unique root of equation N(-x) = N'(x), where N(x) is a cumulative standard normal distribution function, N'(x) = 1/sqrt( 2*Pi )*exp( -(x^2)/2 ).
 * @author Gregory Morse
 */
public class A135040 extends DecimalExpansionSequence {

  private static final CR THREE_HALVES = CR.valueOf(new Q(3, 2));
  private static final UnaryCrFunction INVERSE = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      final CR t = x.square().multiply(CR.HALF);
      // This is increasing on [0,1]: its derivative is (1-x) exp(-x^2/2).
      return t.negate().exp().multiply(CR.ONE.add(x.multiply(
        ComputableReals.SINGLETON.hypergeometric(CR.ONE, THREE_HALVES, t))));
    }
  }.inverseMonotone(CR.ZERO, CR.ONE);

  /** Construct the sequence. */
  public A135040() {
    super(0, INVERSE.execute(CR.PI.divide(2).sqrt()));
  }
}
