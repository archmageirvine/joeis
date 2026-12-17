package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271846 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no 2-cycles and with no more than 2-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271846 extends LambdaSequence {

  /** Construct the sequence. */
  public A271846() {
    super(1, n -> new A271852().matrixElement(n, 2));
  }
}
