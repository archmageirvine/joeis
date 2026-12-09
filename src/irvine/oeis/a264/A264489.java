package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264489 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 2,-1 1,0 2,1 0,-1 -2,-2 or -1,0.
 * @author Gregory Morse
 */
public class A264489 extends LambdaSequence {

  /** Construct the sequence. */
  public A264489() {
    super(1, n -> new A264490().matrixElement(Math.toIntExact(n), 6));
  }
}
