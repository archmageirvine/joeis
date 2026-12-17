package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271678 Number of ways to move elements of an n X n X n triangular array to themselves or a neighbor, with no more than 2-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271678 extends LambdaSequence {

  /** Construct the sequence. */
  public A271678() {
    super(1, n -> new A271684().matrixElement(n, 2));
  }
}
