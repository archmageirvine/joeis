package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264146 Number of (6+1) X (n+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 1,-2 or 1,1.
 * @author Gregory Morse
 */
public class A264146 extends LambdaSequence {

  /** Construct the sequence. */
  public A264146() {
    super(1, n -> new A264142().matrixElement(6, Math.toIntExact(n)));
  }
}
