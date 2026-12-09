package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264242 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,0 1,1 0,-1 -1,1 or 0,-2.
 * @author Gregory Morse
 */
public class A264242 extends LambdaSequence {

  /** Construct the sequence. */
  public A264242() {
    super(1, n -> new A264244().matrixElement(Math.toIntExact(n), 6));
  }
}
