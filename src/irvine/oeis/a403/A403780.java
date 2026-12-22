package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403780 a(n) = A007325(5*n), where A007325 gives the coefficients of the reciprocal of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403780 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403780() {
    super(0, -7, 1, 3, -43, 1);
  }
}
