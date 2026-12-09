package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264529 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change -2,-2 -1,0 0,1 or 1,0.
 * @author Gregory Morse
 */
public class A264529 extends LambdaSequence {

  /** Construct the sequence. */
  public A264529() {
    super(1, n -> new A264534().matrixElement(Math.toIntExact(n), 3));
  }
}
