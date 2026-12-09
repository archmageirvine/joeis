package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264372 Number of (n+1)X(n+1) arrays of permutations of 0..(n+1)^2-1 with each element having directed index change 2,-2 -1,0 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264372 extends LambdaSequence {

  /** Construct the sequence. */
  public A264372() {
    super(1, n -> new A264379().matrixElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
