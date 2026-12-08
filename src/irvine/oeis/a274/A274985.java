package irvine.oeis.a274;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A274985 a(n) = ([n]_phi! - [n]_{1-phi}!)/sqrt(5), where [n]_q! is the q-factorial, phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A274985 extends LambdaSequence {

  /** Construct the sequence. */
  public A274985() {
    super(0, n -> QFactorialPolynomials.golden(n, false));
  }
}
