package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220551 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly one horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220551 extends LambdaSequence {

  /** Construct the sequence. */
  public A220551() {
    super(1, new A220553().strip(6, false));
  }
}
