package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271848 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no 2-cycles and with no more than 4-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271848 extends LambdaSequence {

  /** Construct the sequence. */
  public A271848() {
    super(1, n -> new A271852().matrixElement(n, 4));
  }
}
