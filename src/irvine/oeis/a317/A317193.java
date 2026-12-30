package irvine.oeis.a317;

import irvine.oeis.DifferenceSequence;

/**
 * A317193 First differences of A317192.
 * @author Gregory Morse
 */
public class A317193 extends DifferenceSequence {

  /** Construct the sequence. */
  public A317193() {
    super(1, new A317192());
  }
}
