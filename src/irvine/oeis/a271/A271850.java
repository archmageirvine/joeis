package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271850 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no 2-cycles and with no more than 6-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271850 extends LambdaSequence {

  /** Construct the sequence. */
  public A271850() {
    super(1, n -> new A271852().matrixElement(n, 6));
  }
}
