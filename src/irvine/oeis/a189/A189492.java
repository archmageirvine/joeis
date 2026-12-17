package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189492 Number of arrangements of n+1 nonzero numbers x(i) in -3..3 with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189492 extends LambdaSequence {

  /** Construct the sequence. */
  public A189492() {
    super(1, new A189498().fixedBound(3));
  }
}
