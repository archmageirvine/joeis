package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002520 Theta series of 28-dimensional unimodular lattice with no roots and with no parity vector of norm 4.
 * @author Sean A. Irvine
 */
public class A002520 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002520() {
    super(28, 1, -56, 280);
  }
}
