package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263965 Number of (1+1)X(n+1) arrays of permutations of 0..n*2+1 with each element having index change (+-,+-) 0,0 1,1 or 1,2.
 * @author Gregory Morse
 */
public class A263965 extends LambdaSequence {

  /** Construct the sequence. */
  public A263965() {
    super(1, n -> new A263964().matrixElement(1, Math.toIntExact(n)));
  }
}
