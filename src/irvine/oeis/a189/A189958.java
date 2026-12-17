package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189958 1/4 the number of arrangements of 9 nonzero numbers x(i) in -n..n with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189958 extends LambdaSequence {

  /** Construct the sequence. */
  public A189958() {
    super(1, n -> new A189951().matrixElement(8, n));
  }
}
