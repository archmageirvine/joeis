package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189504 Number of arrangements of 8 nonzero numbers x(i) in -n..n with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189504 extends LambdaSequence {

  /** Construct the sequence. */
  public A189504() {
    super(1, n -> new A189498().matrixElement(7, n));
  }
}
