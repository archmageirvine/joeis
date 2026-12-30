package irvine.oeis.a049;

import irvine.oeis.gf.UnimodularThetaSequence;

/**
 * A049205 Theta series for a certain extremal 42-dimensional unimodular lattice.
 * @author Gregory Morse
 */
public class A049205 extends UnimodularThetaSequence {

  /** Construct the sequence. */
  public A049205() {
    super(42, 1, -84, 1596, -4144, 32256);
  }
}
