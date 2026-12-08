package irvine.oeis.a259;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259618 Decimal expansion of J'_3(1), the first root of the derivative of the Bessel function J_3.
 * @author Gregory Morse
 */
public class A259618 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259618() {
    super(new BesselZero(3, true));
  }
}
