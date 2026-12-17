package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188248 Number of arrangements of n+2 nonzero numbers x(i) in -8..8 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188248 extends LambdaSequence {

  /** Construct the sequence. */
  public A188248() {
    super(1, new A188249().fixedBound(8));
  }
}
