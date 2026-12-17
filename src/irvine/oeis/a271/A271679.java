package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271679 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than 3-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271679 extends LambdaSequence {

  /** Construct the sequence. */
  public A271679() {
    super(1, n -> new A271684().matrixElement(n, 3));
  }
}
