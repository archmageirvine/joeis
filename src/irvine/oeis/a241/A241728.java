package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241728 Number of compositions of n into distinct parts with exactly nine descents.
 * @author Gregory Morse
 */
public class A241728 extends LambdaSequence {

  /** Construct the sequence. */
  public A241728() {
    super(55, new A241719().column(9));
  }
}
