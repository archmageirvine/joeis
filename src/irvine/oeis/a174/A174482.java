package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174482 a(n) = coefficient of x^n/(n-1)! in the n-th iteration of x*exp(x) for n&gt;=1.
 * @author Gregory Morse
 */
public class A174482 extends LambdaSequence {

  /** Construct the sequence. */
  public A174482() {
    super(1, new A174485().iterateDiagonal(0));
  }
}
