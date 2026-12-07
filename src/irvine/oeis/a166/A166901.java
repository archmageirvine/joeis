package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166901 Column 1 of triangle A166900.
 * @author Gregory Morse
 */
public class A166901 extends LambdaSequence {

  /** Construct the sequence. */
  public A166901() {
    super(0, new A166900().column(1, 0));
  }
}
