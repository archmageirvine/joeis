package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002433 Theta series of unique 26-dimensional unimodular lattice T_26 with no roots (and minimal norm 3).
 * @author Sean A. Irvine
 */
public class A002433 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002433() {
    super(26, 1, -52, 156);
  }
}
