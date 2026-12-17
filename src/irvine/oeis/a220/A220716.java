package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220716 Number of ways to reciprocally link elements of an nX5 array either to themselves or to exactly two king-move neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220716 extends LambdaSequence {

  /** Construct the sequence. */
  public A220716() {
    super(1, new A220718().strip(5, false));
  }
}
