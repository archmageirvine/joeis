package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189955 1/4 the number of arrangements of 6 nonzero numbers x(i) in -n..n with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189955 extends LambdaSequence {

  /** Construct the sequence. */
  public A189955() {
    super(1, n -> new A189951().matrixElement(5, n));
  }
}
