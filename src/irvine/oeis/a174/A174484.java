package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174484 a(n) = coefficient of x^n/(n-1)! in the (n+2)-th iteration of x*exp(x) for n&gt;=1.
 * @author Gregory Morse
 */
public class A174484 extends LambdaSequence {

  /** Construct the sequence. */
  public A174484() {
    super(1, new A174485().iterateDiagonal(2));
  }
}
