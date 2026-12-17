package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220731 Number of ways to reciprocally link elements of an 7Xn array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220731 extends LambdaSequence {

  /** Construct the sequence. */
  public A220731() {
    super(1, new A220725().strip(7, true));
  }
}
