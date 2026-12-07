package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174495 a(n) = coefficient of x^n/(n-1)! in the 5-fold iteration of x*exp(x).
 * @author Gregory Morse
 */
public class A174495 extends LambdaSequence {

  /** Construct the sequence. */
  public A174495() {
    super(1, new A174485().iterateRow(5));
  }
}
