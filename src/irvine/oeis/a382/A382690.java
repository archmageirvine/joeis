package irvine.oeis.a382;

import irvine.math.cr.CR;

/**
 * A382690 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372276.
 * @author Gregory Morse
 */
public class A382690 extends A382688 {

  /** Construct the sequence. */
  public A382690() {
    super(CR.valueOf(0.125), CR.valueOf(0.25));
  }
}
