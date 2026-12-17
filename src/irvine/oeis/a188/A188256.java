package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188256 Number of arrangements of 10 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188256 extends LambdaSequence {

  /** Construct the sequence. */
  public A188256() {
    super(1, n -> new A188249().matrixElement(8, n));
  }
}
