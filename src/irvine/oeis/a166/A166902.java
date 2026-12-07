package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166902 Column 2 of triangle A166900.
 * @author Gregory Morse
 */
public class A166902 extends LambdaSequence {

  /** Construct the sequence. */
  public A166902() {
    super(0, new A166900().column(2, 0));
  }
}
