package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220651 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two king-move neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220651 extends LambdaSequence {

  /** Construct the sequence. */
  public A220651() {
    super(1, new A220652().strip(6, false));
  }
}
