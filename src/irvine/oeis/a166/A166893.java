package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166893 Column 3 of triangle A166890.
 * @author Gregory Morse
 */
public class A166893 extends LambdaSequence {

  /** Construct the sequence. */
  public A166893() {
    super(1, new A166890().column(2, 1));
  }
}
