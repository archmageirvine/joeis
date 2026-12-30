package irvine.oeis.a262;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A262360 Fixed points of A262356 and of A262358.
 * @author Gregory Morse
 */
public class A262360 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A262360() {
    super(1, new A262356());
  }
}
