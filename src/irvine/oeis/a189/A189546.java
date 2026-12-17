package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189546 Number of arrangements of 3 nonzero numbers x(i) in -n..n with the sum of trunc(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189546 extends LambdaSequence {

  /** Construct the sequence. */
  public A189546() {
    super(1, n -> new A189545().matrixElement(2, n));
  }
}
