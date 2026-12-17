package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220557 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly one horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220557 extends LambdaSequence {

  /** Construct the sequence. */
  public A220557() {
    super(1, n -> new A220562().matrixElement(n, n));
  }
}
