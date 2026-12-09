package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264876 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,1 0,-1 -2,0 or 1,1.
 * @author Gregory Morse
 */
public class A264876 extends LambdaSequence {

  /** Construct the sequence. */
  public A264876() {
    super(1, n -> new A264878().matrixElement(Math.toIntExact(n), 6));
  }
}
