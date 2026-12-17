package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220552 Number of ways to reciprocally link elements of an n X 7 array either to themselves or to exactly one horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220552 extends LambdaSequence {

  /** Construct the sequence. */
  public A220552() {
    super(1, new A220553().strip(7, false));
  }
}
