package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189945 1/4 the number of arrangements of n+1 nonzero numbers x(i) in -3..3 with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189945 extends LambdaSequence {

  /** Construct the sequence. */
  public A189945() {
    super(1, new A189951().fixedBound(3));
  }
}
