package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264001 Number of (n+1)X(4+1) arrays of permutations of 0..n*5+4 with each element having index change (+-,+-) 0,0 1,2 or 1,0.
 * @author Gregory Morse
 */
public class A264001 extends LambdaSequence {

  /** Construct the sequence. */
  public A264001() {
    super(1, n -> new A264003().matrixElement(Math.toIntExact(n), 4));
  }
}
