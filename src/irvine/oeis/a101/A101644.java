package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;

/**
 * A101644 Second row of array in A101385.
 * @author Gregory Morse
 */
public class A101644 extends LambdaSequence {

  /** Construct the sequence. */
  public A101644() {
    super(1, n -> A101385.product(2, n));
  }
}
