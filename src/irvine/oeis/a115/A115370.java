package irvine.oeis.a115;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A115370 Decimal expansion of first zero of BesselJ(2,z).
 * @author Gregory Morse
 */
public class A115370 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A115370() {
    super(new BesselZero(2, false));
  }
}
