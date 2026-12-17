package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220715 Number of ways to reciprocally link elements of an nX4 array either to themselves or to exactly two king-move neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220715 extends LambdaSequence {

  /** Construct the sequence. */
  public A220715() {
    super(1, new A220718().strip(4, false));
  }
}
