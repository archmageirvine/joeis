package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264219 Number of (2+1) X (n+1) arrays of permutations of 0..n*3+2 with each element having directed index change 0,0 0,1 1,0 -1,0 or 0,-2.
 * @author Gregory Morse
 */
public class A264219 extends LambdaSequence {

  /** Construct the sequence. */
  public A264219() {
    super(1, n -> new A264217().matrixElement(2, Math.toIntExact(n)));
  }
}
