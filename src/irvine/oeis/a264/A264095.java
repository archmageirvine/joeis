package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264095 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264095 extends LambdaSequence {

  /** Construct the sequence. */
  public A264095() {
    super(1, n -> new A264090().matrixElement(6, Math.toIntExact(n)));
  }
}
