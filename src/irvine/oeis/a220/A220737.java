package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220737 Number of ways to reciprocally link elements of an nX7 array either to themselves or to exactly two horizontal, diagonal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220737 extends LambdaSequence {

  /** Construct the sequence. */
  public A220737() {
    super(1, new A220738().strip(7, false));
  }
}
