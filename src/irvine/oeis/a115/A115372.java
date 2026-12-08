package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115372 Decimal expansion of first zero of BesselJ(4,z).
 * @author Gregory Morse
 */
public class A115372 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115372() {
    super(new BesselZero(4, false));
  }
}
