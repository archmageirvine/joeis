package irvine.oeis.a183;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A183604 E.g.f.: Sum_{n&gt;=0} (1+x)^(n^2)*x^n/n!.
 * @author Gregory Morse
 */
public class A183604 extends LambdaSequence {

  /** Construct the sequence. */
  public A183604() {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> Binomial.binomial((long) k * k, n - k).multiply(Functions.FACTORIAL.z(n)).divide(Functions.FACTORIAL.z(k))));
  }
}
