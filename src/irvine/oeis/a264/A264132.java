package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264132 Number of (1+1)X(n+1) arrays of permutations of 0..n*2+1 with each element having index change +-(.,.) 0,0 0,2 or 1,2.
 * @author Gregory Morse
 */
public class A264132 extends LambdaSequence {

  /** Construct the sequence. */
  public A264132() {
    super(1, n -> new A264131().matrixElement(1, Math.toIntExact(n)));
  }
}
