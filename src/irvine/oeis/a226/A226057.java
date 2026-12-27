package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;

/**
 * A226057 E.g.f. A(x) satisfies: A(x)^2 = -x*log(1-A(x)) where A(x) = Sum_{n&gt;=1} a(n)*x^n/n!^2.
 * @author Gregory Morse
 */
public class A226057 extends LambdaSequence {

  /** Construct the sequence. */
  public A226057() {
    super(1, n -> Functions.STIRLING1.z(2 * n - 1, n).abs().multiply(Functions.FACTORIAL.z(n)).divide(Binomial.binomial(2 * n - 1, n)));
  }
}
