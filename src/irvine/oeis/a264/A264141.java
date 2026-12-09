package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264141 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 1,-2 or 1,1.
 * @author Gregory Morse
 */
public class A264141 extends LambdaSequence {

  /** Construct the sequence. */
  public A264141() {
    super(1, n -> new A264142().matrixElement(Math.toIntExact(n), 7));
  }
}
