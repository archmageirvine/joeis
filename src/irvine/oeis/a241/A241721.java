package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241721 Number of compositions of n into distinct parts with exactly two descents.
 * @author Gregory Morse
 */
public class A241721 extends LambdaSequence {

  /** Construct the sequence. */
  public A241721() {
    super(6, new A241719().column(2));
  }
}
