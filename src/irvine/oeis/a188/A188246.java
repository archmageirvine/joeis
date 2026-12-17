package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188246 Number of arrangements of n+2 nonzero numbers x(i) in -6..6 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188246 extends LambdaSequence {

  /** Construct the sequence. */
  public A188246() {
    super(1, new A188249().fixedBound(6));
  }
}
