package irvine.oeis.a382;

import irvine.math.cr.CR;

/**
 * A382687 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372273.
 * @author Gregory Morse
 */
public class A382687 extends A382107 {

  /** Construct the sequence. */
  public A382687() {
    super(CR.valueOf(0.125), CR.valueOf(0.25));
  }
}
