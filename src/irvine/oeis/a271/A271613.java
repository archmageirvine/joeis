package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271613 Number of ways to reciprocally link elements of an n X n X n triangular array with themselves or a neighbor, with no more than 4 elements linked to themselves.
 * @author Gregory Morse
 */
public class A271613 extends LambdaSequence {

  /** Construct the sequence. */
  public A271613() {
    super(1, n -> new A271617().matrixElement(n, 4));
  }
}
