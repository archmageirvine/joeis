package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403784 a(n) = A007325(5*n+4), where A007325 gives the coefficients of the reciprocal of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403784 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403784() {
    super(0, -23, -1, 8, -73, -1);
  }
}
