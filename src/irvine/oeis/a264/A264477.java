package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264477 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having directed index change 0,1 1,0 2,1 or -1,-1.
 * @author Gregory Morse
 */
public class A264477 extends LambdaSequence {

  /** Construct the sequence. */
  public A264477() {
    super(1, n -> new A264476().matrixElement(3, Math.toIntExact(n)));
  }
}
