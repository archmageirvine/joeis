package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241729 Number of compositions of n into distinct parts with exactly ten descents.
 * @author Gregory Morse
 */
public class A241729 extends LambdaSequence {

  /** Construct the sequence. */
  public A241729() {
    super(66, new A241719().column(10));
  }
}
