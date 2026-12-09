package irvine.oeis.a276;

import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A276755 a(n) = A275706(n)^2 + A276688(n)^2 = [n]_{1+i}! * [n]_{1-i}!, where [n]_q! is the q-factorial, i = sqrt(-1).
 * sqrt(-1).
 * @author Gregory Morse
 */
public class A276755 extends LambdaSequence {

  /** Construct the sequence. */
  public A276755() {
    super(0, n -> {
      final Zi f = QFactorialPolynomials.gaussian(n);
      return f.re().square().add(f.im().square());
    });
  }
}
