package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264106 Number of (n+1) X (2+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 0,2 or 1,1.
 * @author Gregory Morse
 */
public class A264106 extends LambdaSequence {

  /** Construct the sequence. */
  public A264106() {
    super(1, n -> new A264110().matrixElement(Math.toIntExact(n), 2));
  }
}
