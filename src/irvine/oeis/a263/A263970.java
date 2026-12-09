package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263970 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having index change (+-,+-) 0,2 1,1 or 1,0.
 * @author Gregory Morse
 */
public class A263970 extends LambdaSequence {

  /** Construct the sequence. */
  public A263970() {
    super(1, n -> new A263973().matrixElement(Math.toIntExact(n), 3));
  }
}
