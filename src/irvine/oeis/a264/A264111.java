package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264111 Number of (1+1) X (n+1) arrays of permutations of 0..n*2+1 with each element having index change +-(.,.) 0,0 0,2 or 1,1.
 * @author Gregory Morse
 */
public class A264111 extends LambdaSequence {

  /** Construct the sequence. */
  public A264111() {
    super(1, n -> new A264110().matrixElement(1, Math.toIntExact(n)));
  }
}
