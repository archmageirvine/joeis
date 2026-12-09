package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264589 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change 1,0 0,-1 1,2 or -1,1.
 * @author Gregory Morse
 */
public class A264589 extends LambdaSequence {

  /** Construct the sequence. */
  public A264589() {
    super(1, n -> new A264583().matrixElement(6, Math.toIntExact(n)));
  }
}
