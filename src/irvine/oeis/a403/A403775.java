package irvine.oeis.a403;

import irvine.oeis.gf.RamanujanThetaPartitions;

/**
 * A403775 a(n) = A003823(5*n), where A003823 gives the coefficients of the Rogers-Ramanujan continued fraction 1 + x/(1 + x^2/(1 + x^3/(1 + ...))).
 * @author Gregory Morse
 */
public class A403775 extends RamanujanThetaPartitions {

  /** Construct the sequence. */
  public A403775() {
    super(0, 1, 1, 4, 49, 1);
  }
}
