package irvine.oeis.a236;

import irvine.oeis.LambdaSequence;

/**
 * A236963 Column 2 of triangle A236961.
 * @author Gregory Morse
 */
public class A236963 extends LambdaSequence {

  /** Construct the sequence. */
  public A236963() {
    super(1, new A236961().column(2, 1));
  }
}
