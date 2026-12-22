package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403779 a(n) = A003823(5*n+4), where A003823 gives the coefficients of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403779 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403779() {
    super(2, 41, -1, 5, 59, 1);
  }
}
