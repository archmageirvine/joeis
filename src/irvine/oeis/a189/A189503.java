package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189503 Number of arrangements of 7 nonzero numbers x(i) in -n..n with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189503 extends LambdaSequence {

  /** Construct the sequence. */
  public A189503() {
    super(1, n -> new A189498().matrixElement(6, n));
  }
}
