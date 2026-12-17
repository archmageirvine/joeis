package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271847 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no 2-cycles and with no more than 3-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271847 extends LambdaSequence {

  /** Construct the sequence. */
  public A271847() {
    super(1, n -> new A271852().matrixElement(n, 3));
  }
}
