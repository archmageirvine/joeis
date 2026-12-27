package irvine.oeis.a382;

import irvine.math.cr.CR;

/**
 * A382689 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372275.
 * @author Gregory Morse
 */
public class A382689 extends A382688 {

  /** Construct the sequence. */
  public A382689() {
    super(CR.valueOf(0.25), CR.valueOf(0.375));
  }
}
