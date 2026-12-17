package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188243 Number of arrangements of n+2 nonzero numbers x(i) in -3..3 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188243 extends LambdaSequence {

  /** Construct the sequence. */
  public A188243() {
    super(1, new A188249().fixedBound(3));
  }
}
