package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264493 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264493 extends LambdaSequence {

  /** Construct the sequence. */
  public A264493() {
    super(1, n -> new A264490().matrixElement(5, Math.toIntExact(n)));
  }
}
