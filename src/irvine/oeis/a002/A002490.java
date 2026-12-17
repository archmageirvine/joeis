package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002490 Theta series of 27-dimensional unimodular lattice with root system A_1 and a parity vector of norm 3.
 * @author Sean A. Irvine
 */
public class A002490 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002490() {
    super(27, 1, -54, 218, -1024);
  }
}
