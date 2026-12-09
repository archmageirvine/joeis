package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263969 Number of (n+1)X(2+1) arrays of permutations of 0..n*3+2 with each element having index change (+-,+-) 0,2 1,1 or 1,0.
 * @author Gregory Morse
 */
public class A263969 extends LambdaSequence {

  /** Construct the sequence. */
  public A263969() {
    super(1, n -> new A263973().matrixElement(Math.toIntExact(n), 2));
  }
}
