package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264425 Number of (4+1)X(n+1) arrays of permutations of 0..n*5+4 with each element having directed index change 0,1 2,2 1,0 -1,2 -2,-1 or -1,-1.
 * @author Gregory Morse
 */
public class A264425 extends LambdaSequence {

  /** Construct the sequence. */
  public A264425() {
    super(1, n -> new A264422().matrixElement(4, Math.toIntExact(n)));
  }
}
