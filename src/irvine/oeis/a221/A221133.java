package irvine.oeis.a221;

import irvine.oeis.LambdaSequence;

/**
 * A221133 Number of n X n arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221133 extends LambdaSequence {

  /** Construct the sequence. */
  public A221133() {
    super(1, n -> new A221139().matrixElement(n, n));
  }
}
