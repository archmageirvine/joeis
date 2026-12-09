package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264286 Number of (2+1) X (n+1) arrays of permutations of 0..n*3+2 with each element having directed index change 0,0 0,1 1,0 or -1,-2.
 * @author Gregory Morse
 */
public class A264286 extends LambdaSequence {

  /** Construct the sequence. */
  public A264286() {
    super(1, n -> new A264285().matrixElement(2, Math.toIntExact(n)));
  }
}
