package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189501 Number of arrangements of 5 nonzero numbers x(i) in -n..n with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189501 extends LambdaSequence {

  /** Construct the sequence. */
  public A189501() {
    super(1, n -> new A189498().matrixElement(4, n));
  }
}
