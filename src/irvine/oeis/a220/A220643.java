package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220643 Number of ways to reciprocally link elements of an n X 7 array either to themselves or to exactly one king-move neighbor.
 * @author Gregory Morse
 */
public class A220643 extends LambdaSequence {

  /** Construct the sequence. */
  public A220643() {
    super(0, new A220644().strip(7, false));
  }
}
