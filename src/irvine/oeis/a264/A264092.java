package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264092 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264092 extends LambdaSequence {

  /** Construct the sequence. */
  public A264092() {
    super(1, n -> new A264090().matrixElement(3, Math.toIntExact(n)));
  }
}
