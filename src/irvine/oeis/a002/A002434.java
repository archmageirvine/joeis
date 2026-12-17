package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002434 Theta series of Borcherds' 27-dimensional unimodular lattice T_27.
 * @author Sean A. Irvine
 */
public class A002434 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002434() {
    super(27, 1, -54, 216, -1024);
  }
}
