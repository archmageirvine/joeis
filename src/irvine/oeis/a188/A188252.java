package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188252 Number of arrangements of 6 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188252 extends LambdaSequence {

  /** Construct the sequence. */
  public A188252() {
    super(1, n -> new A188249().matrixElement(4, n));
  }
}
