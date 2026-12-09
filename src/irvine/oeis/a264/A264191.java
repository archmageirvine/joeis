package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264191 Number of (n+1)X(2+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 0,2 or 2,1.
 * @author Gregory Morse
 */
public class A264191 extends LambdaSequence {

  /** Construct the sequence. */
  public A264191() {
    super(1, n -> new A264195().matrixElement(Math.toIntExact(n), 2));
  }
}
