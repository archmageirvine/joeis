package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166907 Column 2 of triangle A166905.
 * @author Gregory Morse
 */
public class A166907 extends LambdaSequence {

  /** Construct the sequence. */
  public A166907() {
    super(0, new A166905().column(2, 0));
  }
}
