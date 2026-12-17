package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220546 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly one horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220546 extends LambdaSequence {

  /** Construct the sequence. */
  public A220546() {
    super(1, n -> new A220553().matrixElement(n, n));
  }
}
