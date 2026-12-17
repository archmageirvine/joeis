package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189542 Number of arrangements of n+1 nonzero numbers x(i) in -6..6 with the sum of trunc(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189542 extends LambdaSequence {

  /** Construct the sequence. */
  public A189542() {
    super(1, new A189545().fixedBound(6));
  }
}
