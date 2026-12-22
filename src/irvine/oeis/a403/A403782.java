package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403782 a(n) = A007325(5*n+2), where A007325 gives the coefficients of the reciprocal of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403782 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403782() {
    super(0, -17, 1, 7, -67, 1);
  }
}
