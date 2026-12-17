package irvine.oeis.a002;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A002482 Theta series of Borcherds' 27-dimensional unimodular lattice U_27.
 * @author Sean A. Irvine
 */
public class A002482 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A002482() {
    super(27, 1, -54, 216);
  }
}
