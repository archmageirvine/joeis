package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220650 Number of ways to reciprocally link elements of an nX5 array either to themselves or to exactly two king-move neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220650 extends LambdaSequence {

  /** Construct the sequence. */
  public A220650() {
    super(1, new A220652().strip(5, false));
  }
}
