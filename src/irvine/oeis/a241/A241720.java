package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241720 Number of compositions of n into distinct parts with exactly one descent.
 * @author Gregory Morse
 */
public class A241720 extends LambdaSequence {

  /** Construct the sequence. */
  public A241720() {
    super(3, new A241719().column(1));
  }
}
