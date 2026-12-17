package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220596 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220596 extends LambdaSequence {

  /** Construct the sequence. */
  public A220596() {
    super(1, n -> new A220602().matrixElement(n, n));
  }
}
