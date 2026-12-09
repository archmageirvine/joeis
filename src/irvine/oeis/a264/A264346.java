package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264346 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having index change +-(.,.) 0,0 0,1 or 1,2.
 * @author Gregory Morse
 */
public class A264346 extends LambdaSequence {

  /** Construct the sequence. */
  public A264346() {
    super(1, n -> new A264341().matrixElement(6, Math.toIntExact(n)));
  }
}
