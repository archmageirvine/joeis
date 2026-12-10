package irvine.oeis.a401;

import irvine.oeis.FiniteSequence;

/**
 * A401783 Numbers k such that psi(k) = phi(k) + Omega(k)^6.
 * @author Sean A. Irvine
 */
public class A401783 extends FiniteSequence {

  /** Construct the sequence. */
  public A401783() {
    super(1, FINITE, 1, 87, 247, 18060, 21720, 25752, 33592, 41648, 1155840, 1388016, 1390080, 1648128, 2149888, 2665472);
  }
}
