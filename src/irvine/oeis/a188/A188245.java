package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188245 Number of arrangements of n+2 nonzero numbers x(i) in -5..5 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188245 extends LambdaSequence {

  /** Construct the sequence. */
  public A188245() {
    super(1, new A188249().fixedBound(5));
  }
}
