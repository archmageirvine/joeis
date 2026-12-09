package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264063 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 1,2 or 2,-2.
 * @author Gregory Morse
 */
public class A264063 extends LambdaSequence {

  /** Construct the sequence. */
  public A264063() {
    super(1, n -> new A264059().matrixElement(6, Math.toIntExact(n)));
  }
}
