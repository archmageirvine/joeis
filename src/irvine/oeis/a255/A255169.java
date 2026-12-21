package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A255169 Decimal expansion of the sum_{n&gt;=0} n^2/e^n = e(1+e)/(e-1)^3.
 * @author Gregory Morse
 */
public class A255169 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A255169() {
    super(1, CR.E.multiply(CR.ONE.add(CR.E)).divide(CR.E.subtract(1).pow(3)));
  }
}
