package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220675 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220675 extends LambdaSequence {

  /** Construct the sequence. */
  public A220675() {
    super(1, n -> new A220681().matrixElement(n, n));
  }
}
