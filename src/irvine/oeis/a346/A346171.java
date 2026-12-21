package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346171 Decimal expansion of Sum_{k&gt;=1} primepi(k)^2/k!.
 * @author Gregory Morse
 */
public class A346171 extends RapidRationalSum {

  /** Construct the sequence. */
  public A346171() {
    super(1, 2, 8, k -> new Q(Functions.PRIME_PI.z(k).square(), Functions.FACTORIAL.z(k)));
  }
}
