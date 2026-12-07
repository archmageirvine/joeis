package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166885 Column 1 of triangle A166884.
 * @author Gregory Morse
 */
public class A166885 extends LambdaSequence {

  /** Construct the sequence. */
  public A166885() {
    super(1, new A166884().column(0, 1));
  }
}
