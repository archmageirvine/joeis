package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115371 Decimal expansion of first zero of BesselJ(3,z).
 * @author Gregory Morse
 */
public class A115371 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115371() {
    super(new BesselZero(3, false));
  }
}
