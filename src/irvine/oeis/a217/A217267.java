package irvine.oeis.a217;

import irvine.oeis.LambdaSequence;

/**
 * A217267 Number of n X n arrays of occupancy after each element moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A217267 extends LambdaSequence {

  /** Construct the sequence. */
  public A217267() {
    super(1, n -> new A217273().matrixElement(n, n));
  }
}
