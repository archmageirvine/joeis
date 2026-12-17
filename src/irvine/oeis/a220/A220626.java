package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220626 Number of ways to reciprocally link elements of an 7Xn array either to themselves or to exactly one horizontal, diagonal and antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220626 extends LambdaSequence {

  /** Construct the sequence. */
  public A220626() {
    super(1, new A220621().strip(7, true));
  }
}
