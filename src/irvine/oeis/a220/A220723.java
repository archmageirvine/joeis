package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220723 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220723 extends LambdaSequence {

  /** Construct the sequence. */
  public A220723() {
    super(1, new A220725().strip(6, false));
  }
}
