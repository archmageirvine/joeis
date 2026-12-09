package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264088 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264088 extends LambdaSequence {

  /** Construct the sequence. */
  public A264088() {
    super(1, n -> new A264090().matrixElement(Math.toIntExact(n), 6));
  }
}
