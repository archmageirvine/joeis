package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220568 Number of ways to reciprocally link elements of an 7Xn array either to themselves or to exactly one horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220568 extends LambdaSequence {

  /** Construct the sequence. */
  public A220568() {
    super(1, new A220562().strip(7, true));
  }
}
