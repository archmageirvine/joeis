package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264650 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 1,1 2,2 -1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264650 extends LambdaSequence {

  /** Construct the sequence. */
  public A264650() {
    super(1, n -> new A264655().matrixElement(Math.toIntExact(n), 3));
  }
}
