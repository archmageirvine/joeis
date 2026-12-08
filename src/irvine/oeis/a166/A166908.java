package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166908 Column 3 of triangle A166905.
 * @author Gregory Morse
 */
public class A166908 extends LambdaSequence {

  /** Construct the sequence. */
  public A166908() {
    super(0, new A166905().column(3, 0));
  }
}
