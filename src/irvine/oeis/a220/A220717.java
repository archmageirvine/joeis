package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220717 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two king-move neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220717 extends LambdaSequence {

  /** Construct the sequence. */
  public A220717() {
    super(1, new A220718().strip(6, false));
  }
}
