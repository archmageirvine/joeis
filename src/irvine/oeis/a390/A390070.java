package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A390070 Decimal expansion of Sum_{k&gt;=1} zeta(2*k) / (16^k * k * (2*k+1)).
 * @author Gregory Morse
 */
public class A390070 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A390070() {
    super(0, new A006752().getCR().multiply(2).divide(CR.PI).add(CR.PI.divide(2).log()).subtract(1));
  }
}
