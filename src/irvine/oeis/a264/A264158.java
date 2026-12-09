package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264158 Number of (n+1) X (1+1) arrays of permutations of 0..n*2+1 with each element having directed index change 0,1 0,-1 0,2 1,0 -1,0 or 2,0.
 * @author Gregory Morse
 */
public class A264158 extends LambdaSequence {

  /** Construct the sequence. */
  public A264158() {
    super(1, n -> new A264163().matrixElement(Math.toIntExact(n), 1));
  }
}
