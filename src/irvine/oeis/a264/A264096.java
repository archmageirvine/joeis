package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264096 Number of (7+1)X(n+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264096 extends LambdaSequence {

  /** Construct the sequence. */
  public A264096() {
    super(1, n -> new A264090().matrixElement(7, Math.toIntExact(n)));
  }
}
