package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271681 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than 5-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271681 extends LambdaSequence {

  /** Construct the sequence. */
  public A271681() {
    super(1, n -> new A271684().matrixElement(n, 5));
  }
}
