package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271683 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than 7-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271683 extends LambdaSequence {

  /** Construct the sequence. */
  public A271683() {
    super(1, n -> new A271684().matrixElement(n, 7));
  }
}
