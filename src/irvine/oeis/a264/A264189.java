package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264189 Number of (n+1) X (7+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 1,-1 or 2,2.
 * @author Gregory Morse
 */
public class A264189 extends LambdaSequence {

  /** Construct the sequence. */
  public A264189() {
    super(1, n -> new A264190().matrixElement(Math.toIntExact(n), 7));
  }
}
