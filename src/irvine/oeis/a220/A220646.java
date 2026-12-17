package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220646 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two king-move neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220646 extends LambdaSequence {

  /** Construct the sequence. */
  public A220646() {
    super(1, n -> new A220652().matrixElement(n, n));
  }
}
