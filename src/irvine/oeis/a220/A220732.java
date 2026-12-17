package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220732 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal, diagonal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220732 extends LambdaSequence {

  /** Construct the sequence. */
  public A220732() {
    super(1, n -> new A220738().matrixElement(n, n));
  }
}
