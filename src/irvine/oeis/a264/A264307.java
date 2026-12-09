package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264307 Number of (n+1) X (2+1) arrays of permutations of 0..n*3+2 with each element having directed index change 0,0 0,1 1,0 -1,-2 or 0,2.
 * @author Gregory Morse
 */
public class A264307 extends LambdaSequence {

  /** Construct the sequence. */
  public A264307() {
    super(1, n -> new A264313().matrixElement(Math.toIntExact(n), 2));
  }
}
