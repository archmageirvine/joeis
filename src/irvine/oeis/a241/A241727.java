package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241727 Number of compositions of n into distinct parts with exactly eight descents.
 * @author Gregory Morse
 */
public class A241727 extends LambdaSequence {

  /** Construct the sequence. */
  public A241727() {
    super(45, new A241719().column(8));
  }
}
