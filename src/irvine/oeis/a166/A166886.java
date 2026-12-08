package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166886 Column 2 of triangle A166884.
 * @author Gregory Morse
 */
public class A166886 extends LambdaSequence {

  /** Construct the sequence. */
  public A166886() {
    super(1, new A166884().column(1, 1));
  }
}
