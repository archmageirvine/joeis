package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264549 Number of (n+1)X(7+1) arrays of permutations of 0..n*8+7 with each element having directed index change -1,1 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264549 extends LambdaSequence {

  /** Construct the sequence. */
  public A264549() {
    super(1, n -> new A264550().matrixElement(Math.toIntExact(n), 7));
  }
}
