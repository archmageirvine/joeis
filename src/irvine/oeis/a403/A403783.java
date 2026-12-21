package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403783 a(n) = A007325(5*n+3), where A007325 gives the coefficients of the reciprocal of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403783 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403783() {
    super(3, -47, -1, 4, -53, 1);
  }
}
