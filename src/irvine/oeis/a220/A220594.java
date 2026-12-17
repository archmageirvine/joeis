package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220594 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two king-move neighbors.
 * @author Gregory Morse
 */
public class A220594 extends LambdaSequence {

  /** Construct the sequence. */
  public A220594() {
    super(1, new A220595().strip(6, false));
  }
}
