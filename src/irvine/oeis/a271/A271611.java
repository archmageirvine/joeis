package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271611 Number of ways to reciprocally link elements of an n X n X n triangular array with themselves or a neighbor, with no more than 2 elements linked to themselves.
 * @author Gregory Morse
 */
public class A271611 extends LambdaSequence {

  /** Construct the sequence. */
  public A271611() {
    super(1, n -> new A271617().matrixElement(n, 2));
  }
}
