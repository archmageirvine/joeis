package irvine.oeis.a259;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259620 Decimal expansion of J'_5(1), the first root of the derivative of the Bessel function J_5.
 * @author Gregory Morse
 */
public class A259620 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259620() {
    super(new BesselZero(5, true));
  }
}
