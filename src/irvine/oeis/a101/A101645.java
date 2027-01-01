package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;

/**
 * A101645 Third row of array in A101385.
 * @author Gregory Morse
 */
public class A101645 extends LambdaSequence {

  /** Construct the sequence. */
  public A101645() {
    super(1, n -> A101385.product(3, n));
  }
}
