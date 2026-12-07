package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166887 Column 3 of triangle A166884.
 * @author Gregory Morse
 */
public class A166887 extends LambdaSequence {

  /** Construct the sequence. */
  public A166887() {
    super(1, new A166884().column(2, 1));
  }
}
