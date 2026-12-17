package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220730 Number of ways to reciprocally link elements of an 6Xn array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220730 extends LambdaSequence {

  /** Construct the sequence. */
  public A220730() {
    super(1, new A220725().strip(6, true));
  }
}
