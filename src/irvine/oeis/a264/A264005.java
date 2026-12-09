package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264005 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change (+-,+-) 0,0 1,2 or 1,0.
 * @author Gregory Morse
 */
public class A264005 extends LambdaSequence {

  /** Construct the sequence. */
  public A264005() {
    super(1, n -> new A264003().matrixElement(2, Math.toIntExact(n)));
  }
}
