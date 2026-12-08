package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115368 Decimal expansion of first zero of the Bessel function J_0(z).
 * @author Gregory Morse
 */
public class A115368 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115368() {
    super(new BesselZero(0, false));
  }
}
