package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271967 Number of ways to move elements of an n X n X n triangular array to themselves or a neighbor, with no more than 6-1 2-cycles.
 * @author Gregory Morse
 */
public class A271967 extends LambdaSequence {

  /** Construct the sequence. */
  public A271967() {
    super(1, n -> new A271969().matrixElement(n, 6));
  }
}
