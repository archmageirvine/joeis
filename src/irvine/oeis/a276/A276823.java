package irvine.oeis.a276;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A276823 a(n) = 3 * [3*n]_2! / ([2*n+1]_2! * [n+1]_2!), where [n]_q! is the q-factorial.
 * @author Gregory Morse
 */
public class A276823 extends LambdaSequence {

  /** Construct the sequence. */
  public A276823() {
    super(1, n -> QFactorialPolynomials.evaluate(3 * n, 2).multiply(3)
      .divide(QFactorialPolynomials.evaluate(2 * n + 1, 2).multiply(QFactorialPolynomials.evaluate(n + 1, 2))));
  }
}
