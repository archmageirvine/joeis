package irvine.oeis.a259;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259617 Decimal expansion of J'_2(1), the first root of the derivative of the Bessel function J_2.
 * @author Gregory Morse
 */
public class A259617 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259617() {
    super(new BesselZero(2, true));
  }
}
