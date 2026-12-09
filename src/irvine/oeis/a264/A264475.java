package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264475 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change 0,1 1,0 2,1 or -1,-1.
 * @author Gregory Morse
 */
public class A264475 extends LambdaSequence {

  /** Construct the sequence. */
  public A264475() {
    super(1, n -> new A264476().matrixElement(Math.toIntExact(n), 7));
  }
}
