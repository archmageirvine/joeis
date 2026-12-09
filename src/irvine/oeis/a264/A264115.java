package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264115 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 0,2 or 1,1.
 * @author Gregory Morse
 */
public class A264115 extends LambdaSequence {

  /** Construct the sequence. */
  public A264115() {
    super(1, n -> new A264110().matrixElement(5, Math.toIntExact(n)));
  }
}
