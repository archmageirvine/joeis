package irvine.oeis.a259;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259616 Decimal expansion of J'_1(1), the first root of the derivative of the Bessel function J_1.
 * @author Gregory Morse
 */
public class A259616 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259616() {
    super(new BesselZero(1, true));
  }
}
