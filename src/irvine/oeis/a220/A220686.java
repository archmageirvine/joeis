package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220686 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two horizontal, vertical or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220686 extends LambdaSequence {

  /** Construct the sequence. */
  public A220686() {
    super(1, new A220688().strip(6, false));
  }
}
