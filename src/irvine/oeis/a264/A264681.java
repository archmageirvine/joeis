package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264681 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change -1,-1 1,0 -1,-2 -2,-2 or 0,1.
 * @author Gregory Morse
 */
public class A264681 extends LambdaSequence {

  /** Construct the sequence. */
  public A264681() {
    super(1, n -> new A264676().matrixElement(6, Math.toIntExact(n)));
  }
}
