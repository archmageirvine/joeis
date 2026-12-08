package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241724 Number of compositions of n into distinct parts with exactly five descents.
 * @author Gregory Morse
 */
public class A241724 extends LambdaSequence {

  /** Construct the sequence. */
  public A241724() {
    super(21, new A241719().column(5));
  }
}
