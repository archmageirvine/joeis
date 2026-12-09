package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264241 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change 0,0 1,1 0,-1 -1,1 or 0,-2.
 * @author Gregory Morse
 */
public class A264241 extends LambdaSequence {

  /** Construct the sequence. */
  public A264241() {
    super(1, n -> new A264244().matrixElement(Math.toIntExact(n), 5));
  }
}
