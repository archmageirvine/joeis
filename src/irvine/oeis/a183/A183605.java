package irvine.oeis.a183;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A183605 E.g.f.: Sum_{n&gt;=0} (1+x)^(n!)*x^n/n!.
 * @author Gregory Morse
 */
public class A183605 extends LambdaSequence {

  /** Construct the sequence. */
  public A183605() {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> Binomial.binomial(Functions.FACTORIAL.z(k), n - k).multiply(Functions.FACTORIAL.z(n)).divide(Functions.FACTORIAL.z(k))));
  }
}
