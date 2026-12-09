package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264060 Number of (2+1) X (n+1) arrays of permutations of 0..n*3+2 with each element having index change +-(.,.) 0,0 1,2 or 2,-2.
 * @author Gregory Morse
 */
public class A264060 extends LambdaSequence {

  /** Construct the sequence. */
  public A264060() {
    super(1, n -> new A264059().matrixElement(2, Math.toIntExact(n)));
  }
}
