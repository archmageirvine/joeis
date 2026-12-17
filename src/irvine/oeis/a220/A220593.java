package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220593 Number of ways to reciprocally link elements of an nX5 array either to themselves or to exactly two king-move neighbors.
 * @author Gregory Morse
 */
public class A220593 extends LambdaSequence {

  /** Construct the sequence. */
  public A220593() {
    super(1, new A220595().strip(5, false));
  }
}
