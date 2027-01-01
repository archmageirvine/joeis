package irvine.oeis.a097;

import irvine.oeis.LambdaSequence;

/**
 * A097511 Rightmost terms of the triangle A097825.
 * @author Gregory Morse
 */
public class A097511 extends LambdaSequence {

  /** Construct the sequence. */
  public A097511() {
    super(1, n -> A097825.term(n, n));
  }
}
