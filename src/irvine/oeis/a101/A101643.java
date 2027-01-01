package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;

/**
 * A101643 First row of array in A101385.
 * @author Gregory Morse
 */
public class A101643 extends LambdaSequence {

  /** Construct the sequence. */
  public A101643() {
    super(1, n -> A101385.product(1, n));
  }
}
