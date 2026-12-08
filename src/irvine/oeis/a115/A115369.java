package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115369 Decimal expansion of first zero of BesselJ(1,z).
 * @author Gregory Morse
 */
public class A115369 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115369() {
    super(new BesselZero(1, false));
  }
}
