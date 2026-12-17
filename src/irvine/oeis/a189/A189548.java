package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189548 Number of arrangements of 5 nonzero numbers x(i) in -n..n with the sum of trunc(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189548 extends LambdaSequence {

  /** Construct the sequence. */
  public A189548() {
    super(1, n -> new A189545().matrixElement(4, n));
  }
}
