package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189550 Number of arrangements of 7 nonzero numbers x(i) in -n..n with the sum of trunc(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189550 extends LambdaSequence {

  /** Construct the sequence. */
  public A189550() {
    super(1, n -> new A189545().matrixElement(6, n));
  }
}
