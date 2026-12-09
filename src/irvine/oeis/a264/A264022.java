package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264022 Number of (7+1)X(n+1) arrays of permutations of 0..n*8+7 with each element having index change +-(.,.) 0,0 1,2 or 2,2.
 * @author Gregory Morse
 */
public class A264022 extends LambdaSequence {

  /** Construct the sequence. */
  public A264022() {
    super(1, n -> new A264017().matrixElement(7, Math.toIntExact(n)));
  }
}
