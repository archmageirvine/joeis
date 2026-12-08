package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166891 Column 1 of triangle A166890.
 * @author Gregory Morse
 */
public class A166891 extends LambdaSequence {

  /** Construct the sequence. */
  public A166891() {
    super(1, new A166890().column(0, 1));
  }
}
