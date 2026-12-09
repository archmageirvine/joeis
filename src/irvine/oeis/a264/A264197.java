package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264197 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 0,2 or 2,1.
 * @author Gregory Morse
 */
public class A264197 extends LambdaSequence {

  /** Construct the sequence. */
  public A264197() {
    super(1, n -> new A264195().matrixElement(3, Math.toIntExact(n)));
  }
}
