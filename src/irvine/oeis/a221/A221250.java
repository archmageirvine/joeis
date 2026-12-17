package irvine.oeis.a221;

import irvine.oeis.LambdaSequence;

/**
 * A221250 Number of n X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221250 extends LambdaSequence {

  /** Construct the sequence. */
  public A221250() {
    super(1, n -> new A221255().matrixElement(n, n));
  }
}
