package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166903 Column 3 of triangle A166900.
 * @author Gregory Morse
 */
public class A166903 extends LambdaSequence {

  /** Construct the sequence. */
  public A166903() {
    super(0, new A166900().column(3, 0));
  }
}
