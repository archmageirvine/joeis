package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264020 Number of (5+1)X(n+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 1,2 or 2,2.
 * @author Gregory Morse
 */
public class A264020 extends LambdaSequence {

  /** Construct the sequence. */
  public A264020() {
    super(1, n -> new A264017().matrixElement(5, Math.toIntExact(n)));
  }
}
