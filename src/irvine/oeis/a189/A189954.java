package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189954 1/4 the number of arrangements of 5 nonzero numbers x(i) in -n..n with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189954 extends LambdaSequence {

  /** Construct the sequence. */
  public A189954() {
    super(1, n -> new A189951().matrixElement(4, n));
  }
}
