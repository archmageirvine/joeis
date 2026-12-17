package irvine.oeis.a221;

import irvine.oeis.LambdaSequence;

/**
 * A221081 Number of n X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221081 extends LambdaSequence {

  /** Construct the sequence. */
  public A221081() {
    super(1, n -> new A221087().matrixElement(n, n));
  }
}
