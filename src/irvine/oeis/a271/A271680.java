package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271680 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than 4-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271680 extends LambdaSequence {

  /** Construct the sequence. */
  public A271680() {
    super(1, n -> new A271684().matrixElement(n, 4));
  }
}
