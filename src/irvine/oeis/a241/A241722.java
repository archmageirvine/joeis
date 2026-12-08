package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241722 Number of compositions of n into distinct parts with exactly three descents.
 * @author Gregory Morse
 */
public class A241722 extends LambdaSequence {

  /** Construct the sequence. */
  public A241722() {
    super(10, new A241719().column(3));
  }
}
