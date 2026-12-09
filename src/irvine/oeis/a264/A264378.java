package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264378 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change 2,-2 -1,0 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264378 extends LambdaSequence {

  /** Construct the sequence. */
  public A264378() {
    super(1, n -> new A264379().matrixElement(Math.toIntExact(n), 7));
  }
}
