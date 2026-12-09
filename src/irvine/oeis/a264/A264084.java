package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264084 Number of (n+1)X(n+1) arrays of permutations of 0..(n+1)^2-1 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264084 extends LambdaSequence {

  /** Construct the sequence. */
  public A264084() {
    super(1, n -> new A264090().matrixElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
