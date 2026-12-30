package irvine.oeis.a401;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A401283 Number of 2n X n binary matrices with all column sums 2 and row sums at most 2.
 * @author Gregory Morse
 */
public class A401283 extends CentralTermSequence {

  /** Construct the sequence. */
  public A401283() {
    super(0, new A401281());
  }
}
