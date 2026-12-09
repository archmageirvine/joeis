package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264287 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having directed index change 0,0 0,1 1,0 or -1,-2.
 * @author Gregory Morse
 */
public class A264287 extends LambdaSequence {

  /** Construct the sequence. */
  public A264287() {
    super(1, n -> new A264285().matrixElement(3, Math.toIntExact(n)));
  }
}
