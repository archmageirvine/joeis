package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166906 Column 1 of triangle A166905.
 * @author Gregory Morse
 */
public class A166906 extends LambdaSequence {

  /** Construct the sequence. */
  public A166906() {
    super(0, new A166905().column(1, 0));
  }
}
