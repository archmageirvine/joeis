package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189537 Number of arrangements of n+1 nonzero numbers x(i) in -n..n with the sum of trunc(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189537 extends LambdaSequence {

  /** Construct the sequence. */
  public A189537() {
    super(1, n -> new A189545().matrixElement(n, n));
  }
}
