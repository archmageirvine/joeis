package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264675 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change -1,-1 1,0 -1,-2 -2,-2 or 0,1.
 * @author Gregory Morse
 */
public class A264675 extends LambdaSequence {

  /** Construct the sequence. */
  public A264675() {
    super(1, n -> new A264676().matrixElement(Math.toIntExact(n), 7));
  }
}
