package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264578 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 1,0 0,-1 1,2 or -1,1.
 * @author Gregory Morse
 */
public class A264578 extends LambdaSequence {

  /** Construct the sequence. */
  public A264578() {
    super(1, n -> new A264583().matrixElement(Math.toIntExact(n), 3));
  }
}
