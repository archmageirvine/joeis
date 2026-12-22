package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403777 a(n) = A003823(5*n+2), where A003823 gives the coefficients of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403777 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403777() {
    super(1, 29, -1, 8, 71, 1);
  }
}
