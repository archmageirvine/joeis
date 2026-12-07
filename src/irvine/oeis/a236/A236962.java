package irvine.oeis.a236;

import irvine.oeis.LambdaSequence;

/**
 * A236962 Column 1 of triangle A236961.
 * @author Gregory Morse
 */
public class A236962 extends LambdaSequence {

  /** Construct the sequence. */
  public A236962() {
    super(1, new A236961().column(1, 1));
  }
}
