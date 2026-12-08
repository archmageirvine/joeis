package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174483 a(n) = coefficient of x^n/(n-1)! in the (n+1)-th iteration of x*exp(x) for n&gt;=1.
 * @author Gregory Morse
 */
public class A174483 extends LambdaSequence {

  /** Construct the sequence. */
  public A174483() {
    super(1, new A174485().iterateDiagonal(1));
  }
}
