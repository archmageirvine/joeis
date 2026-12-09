package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264267 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 1,0 or 1,2.
 * @author Gregory Morse
 */
public class A264267 extends LambdaSequence {

  /** Construct the sequence. */
  public A264267() {
    super(1, n -> new A264272().matrixElement(Math.toIntExact(n), 3));
  }
}
