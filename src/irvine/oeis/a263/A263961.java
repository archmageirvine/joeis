package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263961 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having index change (+-,+-) 0,0 1,1 or 1,2.
 * @author Gregory Morse
 */
public class A263961 extends LambdaSequence {

  /** Construct the sequence. */
  public A263961() {
    super(1, n -> new A263964().matrixElement(Math.toIntExact(n), 3));
  }
}
