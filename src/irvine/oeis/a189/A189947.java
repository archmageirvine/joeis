package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189947 1/4 the number of arrangements of n+1 nonzero numbers x(i) in -5..5 with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189947 extends LambdaSequence {

  /** Construct the sequence. */
  public A189947() {
    super(1, new A189951().fixedBound(5));
  }
}
