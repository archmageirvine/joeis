package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271616 Number of ways to reciprocally link elements of an n X n X n triangular array with themselves or a neighbor, with no more than 7 elements linked to themselves.
 * @author Gregory Morse
 */
public class A271616 extends LambdaSequence {

  /** Construct the sequence. */
  public A271616() {
    super(1, n -> new A271617().matrixElement(n, 7));
  }
}
