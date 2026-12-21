package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A195423 Decimal expansion of -2B = sum(r in Z, 1/(r*(1-r))), where Z is the set of zeros of the Riemann zeta function which lie in the strip 0 &lt;= Re(z) &lt;= 1.
 * @author Gregory Morse
 */
public class A195423 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A195423() {
    super(0, CR.GAMMA.subtract(CR.PI.multiply(4).log()).add(2));
  }
}
