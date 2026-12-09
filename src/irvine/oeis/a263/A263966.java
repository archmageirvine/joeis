package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263966 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change (+-,+-) 0,0 1,1 or 1,2.
 * @author Gregory Morse
 */
public class A263966 extends LambdaSequence {

  /** Construct the sequence. */
  public A263966() {
    super(1, n -> new A263964().matrixElement(2, Math.toIntExact(n)));
  }
}
