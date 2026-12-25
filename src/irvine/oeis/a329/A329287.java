package irvine.oeis.a329;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A329287 Decimal expansion of the quantile z_0.99999 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329287 extends DecimalExpansionSequence {

  private static final UnaryCrFunction INVERSE = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      return CrFunctions.ERFC.cr(x);
    }
  }.inverseMonotone(CR.TWO, CR.FOUR);

  /** Construct the sequence. */
  public A329287() {
    this(new Q(1, 50000));
  }

  /**
   * Construct the expansion at a specified upper-tail probability.
   * @param tail twice the probability above the quantile
   */
  protected A329287(final Q tail) {
    super(1, INVERSE.execute(CR.valueOf(tail)).multiply(CR.TWO.sqrt()));
  }
}
