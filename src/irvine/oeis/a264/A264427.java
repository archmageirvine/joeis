package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264427 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,1 2,2 1,0 -1,2 -2,-1 or -1,-1.
 * @author Gregory Morse
 */
public class A264427 extends LambdaSequence {

  /** Construct the sequence. */
  public A264427() {
    super(1, n -> new A264422().matrixElement(6, Math.toIntExact(n)));
  }
}
