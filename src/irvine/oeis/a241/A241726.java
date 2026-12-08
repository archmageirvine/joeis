package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;

/**
 * A241726 Number of compositions of n into distinct parts with exactly seven descents.
 * @author Gregory Morse
 */
public class A241726 extends LambdaSequence {

  /** Construct the sequence. */
  public A241726() {
    super(36, new A241719().column(7));
  }
}
