package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220628 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220628 extends LambdaSequence {

  /** Construct the sequence. */
  public A220628() {
    super(1, n -> new A220632().matrixElement(n, n));
  }
}
