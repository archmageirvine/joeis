package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241725 Number of compositions of n into distinct parts with exactly six descents.
 * @author Gregory Morse
 */
public class A241725 extends LambdaSequence {

  /** Construct the sequence. */
  public A241725() {
    super(28, new A241719().column(6));
  }
}
