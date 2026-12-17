package irvine.oeis.a271;

import irvine.oeis.LambdaSequence;

/**
 * A271851 Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no 2-cycles and with no more than 7-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271851 extends LambdaSequence {

  /** Construct the sequence. */
  public A271851() {
    super(1, n -> new A271852().matrixElement(n, 7));
  }
}
