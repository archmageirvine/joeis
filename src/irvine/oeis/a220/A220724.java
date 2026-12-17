package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220724 Number of ways to reciprocally link elements of an n X 7 array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220724 extends LambdaSequence {

  /** Construct the sequence. */
  public A220724() {
    super(1, new A220725().strip(7, false));
  }
}
