package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264505 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change -1,1 0,-1 0,1 or 1,0.
 * @author Gregory Morse
 */
public class A264505 extends LambdaSequence {

  /** Construct the sequence. */
  public A264505() {
    super(1, n -> new A264506().matrixElement(Math.toIntExact(n), 7));
  }
}
