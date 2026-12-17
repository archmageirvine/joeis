package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271962 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than 1-1 2-cycles.
 * @author Gregory Morse
 */
public class A271962 extends LambdaSequence {

  /** Construct the sequence. */
  public A271962() {
    super(1, n -> new A271969().matrixElement(n, 1));
  }
}
