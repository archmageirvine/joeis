package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403778 a(n) = A003823(5*n+3), where A003823 gives the coefficients of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403778 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403778() {
    super(0, 19, -1, 1, 31, -1);
  }
}
