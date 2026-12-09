package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264196 Number of (2+1)X(n+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 0,2 or 2,1.
 * @author Gregory Morse
 */
public class A264196 extends LambdaSequence {

  /** Construct the sequence. */
  public A264196() {
    super(1, n -> new A264195().matrixElement(2, Math.toIntExact(n)));
  }
}
