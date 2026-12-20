package irvine.oeis.a028;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A028343 Expansion of Product_{i&gt;=1} (1-x^i)^(1/i); also of exp(- Sum_{n&gt;=1}(d(n)*x^n/n)) where d(n) is the number of divisors of n.
 * @author Sean A. Irvine
 */
public class A028343 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A028343() {
    super(new LambdaSequence(1, n -> Functions.FACTORIAL.z(n - 1).multiply(Functions.SIGMA0.z(n)).negate()));
  }
}
