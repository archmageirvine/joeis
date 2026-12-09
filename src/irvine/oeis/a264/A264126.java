package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264126 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 1,-2 or 2,-1.
 * @author Gregory Morse
 */
public class A264126 extends LambdaSequence {

  /** Construct the sequence. */
  public A264126() {
    super(1, n -> new A264128().matrixElement(Math.toIntExact(n), 6));
  }
}
