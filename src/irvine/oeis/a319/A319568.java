package irvine.oeis.a319;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A319568 Given the two curves y = exp(-x) and y = 2/(exp(x) + exp(x/2)), draw a line tangent to both. This sequence is the decimal expansion of the (negated) x-coordinate of the point at which the line touches y = 2/(exp(x) + exp(x/2)).
 * @author Gregory Morse
 */
public class A319568 extends DecimalExpansionSequence {

  // For the two abscissae b < 0 and c > 0, put h = c - b.
  static final CR H = new UnaryCrFunction() {
    @Override
    public CR execute(final CR h) {
      return CR.ONE.add(h).square().subtract(CR.ONE.subtract(h).multiply(2).multiply(h.exp()));
    }
  }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO);

  /** Construct the sequence. */
  public A319568() {
    super(0, H.multiply(2).divide(CR.ONE.subtract(H)).log().multiply(2));
  }
}
