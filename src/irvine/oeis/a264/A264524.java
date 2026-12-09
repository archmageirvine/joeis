package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264524 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change -1,0 0,2 -1,-2 or 1,0.
 * @author Gregory Morse
 */
public class A264524 extends LambdaSequence {

  /** Construct the sequence. */
  public A264524() {
    super(1, n -> new A264520().matrixElement(6, Math.toIntExact(n)));
  }
}
