package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264371 Number of (7+1) X (n+1) arrays of permutations of 0..n*8+7 with each element having directed index change 0,0 0,2 1,0 or -1,-2.
 * @author Gregory Morse
 */
public class A264371 extends LambdaSequence {

  /** Construct the sequence. */
  public A264371() {
    super(1, n -> new A264364().matrixElement(7, Math.toIntExact(n)));
  }
}
