package irvine.oeis.a236;

import irvine.oeis.LambdaSequence;

/**
 * A236964 Column 3 of triangle A236961.
 * @author Gregory Morse
 */
public class A236964 extends LambdaSequence {

  /** Construct the sequence. */
  public A236964() {
    super(1, new A236961().column(3, 1));
  }
}
