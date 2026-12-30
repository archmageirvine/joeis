package irvine.oeis.a065;

import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065434 Decimal expansion of imaginary part of 2nd nontrivial zero of Riemann zeta function.
 * @author Gregory Morse
 */
public class A065434 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065434() {
    super(2, new ZetaZero(2));
  }
}
