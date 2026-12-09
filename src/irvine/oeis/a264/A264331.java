package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264331 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change -1,1 1,0 1,-1 or 0,-1.
 * @author Gregory Morse
 */
public class A264331 extends LambdaSequence {

  /** Construct the sequence. */
  public A264331() {
    super(1, n -> new A264336().matrixElement(Math.toIntExact(n), 3));
  }
}
