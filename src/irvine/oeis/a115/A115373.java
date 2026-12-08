package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115373 Decimal expansion of first zero of BesselJ(5,z).
 * @author Gregory Morse
 */
public class A115373 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115373() {
    super(new BesselZero(5, false));
  }
}
