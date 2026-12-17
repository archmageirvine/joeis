package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188254 Number of arrangements of 8 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188254 extends LambdaSequence {

  /** Construct the sequence. */
  public A188254() {
    super(1, n -> new A188249().matrixElement(6, n));
  }
}
