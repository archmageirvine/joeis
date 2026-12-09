package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263813 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having index change (+-,+-) 0,0 0,1 0,2 or 1,0.
 * @author Gregory Morse
 */
public class A263813 extends LambdaSequence {

  /** Construct the sequence. */
  public A263813() {
    super(1, n -> new A263816().matrixElement(Math.toIntExact(n), 3));
  }
}
