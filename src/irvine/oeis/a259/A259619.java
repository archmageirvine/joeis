package irvine.oeis.a259;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259619 Decimal expansion of J'_4(1), the first root of the derivative of the Bessel function J_4.
 * @author Gregory Morse
 */
public class A259619 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259619() {
    super(new BesselZero(4, true));
  }
}
