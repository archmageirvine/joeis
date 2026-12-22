package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403776 a(n) = A003823(5*n+1), where A003823 gives the coefficients of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403776 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403776() {
    super(0, 11, 1, 6, 61, 1);
  }
}
