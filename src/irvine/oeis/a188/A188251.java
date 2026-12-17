package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188251 Number of arrangements of 5 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188251 extends LambdaSequence {

  /** Construct the sequence. */
  public A188251() {
    super(1, n -> new A188249().matrixElement(3, n));
  }
}
