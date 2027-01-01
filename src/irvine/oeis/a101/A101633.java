package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;

/**
 * A101633 Main diagonal of array in A101385.
 * @author Gregory Morse
 */
public class A101633 extends LambdaSequence {

  /** Construct the sequence. */
  public A101633() {
    super(1, n -> A101385.product(n, n));
  }
}
