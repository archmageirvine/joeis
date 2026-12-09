package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264256 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change 0,1 0,-1 0,2 1,0 or -1,0.
 * @author Gregory Morse
 */
public class A264256 extends LambdaSequence {

  /** Construct the sequence. */
  public A264256() {
    super(1, n -> new A264257().matrixElement(Math.toIntExact(n), 7));
  }
}
