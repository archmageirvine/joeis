package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220719 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220719 extends LambdaSequence {

  /** Construct the sequence. */
  public A220719() {
    super(1, n -> new A220725().matrixElement(n, n));
  }
}
