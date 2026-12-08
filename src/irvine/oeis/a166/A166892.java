package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166892 Column 2 of triangle A166890.
 * @author Gregory Morse
 */
public class A166892 extends LambdaSequence {

  /** Construct the sequence. */
  public A166892() {
    super(1, new A166890().column(1, 1));
  }
}
