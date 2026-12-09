package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264314 Number of (1+1)X(n+1) arrays of permutations of 0..n*2+1 with each element having directed index change 0,0 0,1 1,0 -1,-2 or 0,2.
 * @author Gregory Morse
 */
public class A264314 extends LambdaSequence {

  /** Construct the sequence. */
  public A264314() {
    super(1, n -> new A264313().matrixElement(1, Math.toIntExact(n)));
  }
}
