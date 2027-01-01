package irvine.oeis.a097;

import irvine.oeis.LambdaSequence;

/**
 * A097510 Leftmost terms of the triangle A097825.
 * @author Gregory Morse
 */
public class A097510 extends LambdaSequence {

  /** Construct the sequence. */
  public A097510() {
    super(1, n -> A097825.term(n, 1));
  }
}
