package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002519 Theta series of 28-dimensional unimodular lattice with no roots and a parity vector of norm 4.
 * @author Sean A. Irvine
 */
public class A002519 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002519() {
    super(28, 1, -56, 280, -512);
  }
}
