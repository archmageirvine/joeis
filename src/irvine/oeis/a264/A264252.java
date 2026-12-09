package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264252 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 0,1 0,-1 0,2 1,0 or -1,0.
 * @author Gregory Morse
 */
public class A264252 extends LambdaSequence {

  /** Construct the sequence. */
  public A264252() {
    super(1, n -> new A264257().matrixElement(Math.toIntExact(n), 3));
  }
}
