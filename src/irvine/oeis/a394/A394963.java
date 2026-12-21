package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394963 Decimal expansion of Sum_{k&gt;=1} 1/(k*sinh(k*Pi))^2.
 * @author Gregory Morse
 */
public class A394963 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394963() {
    super(0, new A006752().getCR().multiply(2).divide(3).subtract(CR.PI.square().multiply(11).divide(180)));
  }
}
