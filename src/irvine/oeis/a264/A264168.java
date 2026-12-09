package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264168 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 0,0 0,1 1,0 -2,-1 or -1,-2.
 * @author Gregory Morse
 */
public class A264168 extends LambdaSequence {

  /** Construct the sequence. */
  public A264168() {
    super(1, n -> new A264172().matrixElement(Math.toIntExact(n), 3));
  }
}
