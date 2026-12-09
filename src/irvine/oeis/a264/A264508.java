package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264508 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having directed index change -1,1 0,-1 0,1 or 1,0.
 * @author Gregory Morse
 */
public class A264508 extends LambdaSequence {

  /** Construct the sequence. */
  public A264508() {
    super(1, n -> new A264506().matrixElement(2, Math.toIntExact(n)));
  }
}
