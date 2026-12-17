package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220736 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two horizontal, diagonal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220736 extends LambdaSequence {

  /** Construct the sequence. */
  public A220736() {
    super(1, new A220738().strip(6, false));
  }
}
