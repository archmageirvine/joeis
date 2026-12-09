package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264055 Number of (n+1) X (3+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 1,2 or 2,-2.
 * @author Gregory Morse
 */
public class A264055 extends LambdaSequence {

  /** Construct the sequence. */
  public A264055() {
    super(1, n -> new A264059().matrixElement(Math.toIntExact(n), 3));
  }
}
