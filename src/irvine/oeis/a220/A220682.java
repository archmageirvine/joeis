package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220682 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal, vertical or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220682 extends LambdaSequence {

  /** Construct the sequence. */
  public A220682() {
    super(1, n -> new A220688().matrixElement(n, n));
  }
}
