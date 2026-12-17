package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188250 Number of arrangements of 4 nonzero numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188250 extends LambdaSequence {

  /** Construct the sequence. */
  public A188250() {
    super(1, n -> new A188249().matrixElement(2, n));
  }
}
