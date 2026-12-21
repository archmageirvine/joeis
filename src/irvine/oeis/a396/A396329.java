package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396329 Decimal expansion of lim_{s-&gt;1} Pi^(s/2)/(s*(s-1)*Gamma(s/2)) - 1/(s-1).
 * @author Gregory Morse
 */
public class A396329 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396329() {
    super(0, CR.LOG2.add(CR.PI.log().divide(2)).subtract(1).add(CR.GAMMA.divide(2)));
  }
}
