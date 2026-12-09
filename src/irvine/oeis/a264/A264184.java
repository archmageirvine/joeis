package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264184 Number of (n+1)X(2+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 1,-1 or 2,2.
 * @author Gregory Morse
 */
public class A264184 extends LambdaSequence {

  /** Construct the sequence. */
  public A264184() {
    super(1, n -> new A264190().matrixElement(Math.toIntExact(n), 2));
  }
}
