package irvine.oeis.a276;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A276688 a(n) = Im([n]_{1+i}!), where [n]_q! is the q-factorial, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A276688 extends LambdaSequence {

  /** Construct the sequence. */
  public A276688() {
    super(0, n -> QFactorialPolynomials.gaussian(n).im());
  }
}
