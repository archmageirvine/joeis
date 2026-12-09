package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264494 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264494 extends LambdaSequence {

  /** Construct the sequence. */
  public A264494() {
    super(1, n -> new A264490().matrixElement(6, Math.toIntExact(n)));
  }
}
