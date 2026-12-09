package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264171 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 0,0 0,1 1,0 -2,-1 or -1,-2.
 * @author Gregory Morse
 */
public class A264171 extends LambdaSequence {

  /** Construct the sequence. */
  public A264171() {
    super(1, n -> new A264172().matrixElement(Math.toIntExact(n), 6));
  }
}
