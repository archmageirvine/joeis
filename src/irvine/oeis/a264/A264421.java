package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264421 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,1 2,2 1,0 -1,2 -2,-1 or -1,-1.
 * @author Gregory Morse
 */
public class A264421 extends LambdaSequence {

  /** Construct the sequence. */
  public A264421() {
    super(1, n -> new A264422().matrixElement(Math.toIntExact(n), 6));
  }
}
