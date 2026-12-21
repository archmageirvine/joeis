package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396328 Decimal expansion of Product_{k&gt;=1} exp(-2/k)*(1 + 2/k + 5/(4*k^2)).
 * @author Gregory Morse
 */
public class A396328 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396328() {
    super(0, CR.EIGHT.divide(CR.PI.multiply(5)).multiply(CR.valueOf(-2).multiply(CR.GAMMA).exp()).multiply(CR.PI.divide(2).sinh()));
  }
}
