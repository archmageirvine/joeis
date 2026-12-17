package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271614 Number of ways to reciprocally link elements of an n X n X n triangular array with themselves or a neighbor, with no more than 5 elements linked to themselves.
 * @author Gregory Morse
 */
public class A271614 extends LambdaSequence {

  /** Construct the sequence. */
  public A271614() {
    super(1, n -> new A271617().matrixElement(n, 5));
  }
}
