package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259928 Decimal expansion of the infinite double sum S = Sum_{m&gt;=1} (Sum_{n&gt;=1} 1/(m^2*n*(m+n)^3)).
 * @author Gregory Morse
 */
public class A259928 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259928() {
    super(0, CR.PI.pow(6).divide(5670));
  }
}
