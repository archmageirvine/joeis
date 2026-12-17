package irvine.oeis.a221;

import irvine.oeis.LambdaSequence;

/**
 * A221120 Number of n X n arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221120 extends LambdaSequence {

  /** Construct the sequence. */
  public A221120() {
    super(1, n -> new A221125().matrixElement(n, n));
  }
}
