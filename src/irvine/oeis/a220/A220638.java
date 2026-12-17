package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220638 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly one king-move neighbor.
 * @author Gregory Morse
 */
public class A220638 extends LambdaSequence {

  /** Construct the sequence. */
  public A220638() {
    super(0, n -> new A220644().matrixElement(n, n));
  }
}
