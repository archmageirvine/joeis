package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220615 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly one horizontal, diagonal and antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220615 extends LambdaSequence {

  /** Construct the sequence. */
  public A220615() {
    super(1, n -> new A220621().matrixElement(n, n));
  }
}
