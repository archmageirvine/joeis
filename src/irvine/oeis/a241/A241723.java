package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241723 Number of compositions of n into distinct parts with exactly four descents.
 * @author Gregory Morse
 */
public class A241723 extends LambdaSequence {

  /** Construct the sequence. */
  public A241723() {
    super(15, new A241719().column(4));
  }
}
