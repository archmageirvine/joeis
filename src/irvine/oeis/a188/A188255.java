package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188255 Number of arrangements of 9 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188255 extends LambdaSequence {

  /** Construct the sequence. */
  public A188255() {
    super(1, n -> new A188249().matrixElement(7, n));
  }
}
