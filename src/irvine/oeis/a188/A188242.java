package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188242 Number of arrangements of n+2 nonzero numbers x(i) in -2..2 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188242 extends LambdaSequence {

  /** Construct the sequence. */
  public A188242() {
    super(1, new A188249().fixedBound(2));
  }
}
