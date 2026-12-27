package irvine.oeis.a382;

import irvine.math.cr.CR;

/**
 * A382686 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372272.
 * @author Gregory Morse
 */
public class A382686 extends A382107 {

  /** Construct the sequence. */
  public A382686() {
    super(CR.valueOf(0.25), CR.valueOf(0.375));
  }
}
