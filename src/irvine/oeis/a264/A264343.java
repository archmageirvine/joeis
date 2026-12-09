package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264343 Number of (3+1) X (n+1) arrays of permutations of 0..n*4+3 with each element having index change +-(.,.) 0,0 0,1 or 1,2.
 * @author Gregory Morse
 */
public class A264343 extends LambdaSequence {

  /** Construct the sequence. */
  public A264343() {
    super(1, n -> new A264341().matrixElement(3, Math.toIntExact(n)));
  }
}
