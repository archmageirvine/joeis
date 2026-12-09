package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264552 Number of (3+1)X(n+1) arrays of permutations of 0..n*4+3 with each element having directed index change -1,1 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264552 extends LambdaSequence {

  /** Construct the sequence. */
  public A264552() {
    super(1, n -> new A264550().matrixElement(3, Math.toIntExact(n)));
  }
}
