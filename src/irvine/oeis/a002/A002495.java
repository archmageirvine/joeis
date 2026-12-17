package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002495 Theta series of 27-dimensional unimodular lattice with root system A_1 with no parity vector of norm 3.
 * @author Sean A. Irvine
 */
public class A002495 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002495() {
    super(27, 1, -54, 218);
  }
}
