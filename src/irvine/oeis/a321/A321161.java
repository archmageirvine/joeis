package irvine.oeis.a321;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A321161 Decimal expansion of Wilf's formula: Product_{k&gt;=1} exp(-1/k)*(1 + 1/k + 1/(2*k^2)) = exp(-gamma)*cosh(Pi/2)/(Pi/2).
 * @author Gregory Morse
 */
public class A321161 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A321161() {
    super(0, CR.GAMMA.negate().exp().multiply(CR.PI.divide(2).cosh()).divide(CR.PI.divide(2)));
  }
}
