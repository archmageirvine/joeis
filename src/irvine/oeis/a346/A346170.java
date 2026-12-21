package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346170 Decimal expansion of Sum_{k&gt;=1} 2^primepi(k)/k!.
 * @author Gregory Morse
 */
public class A346170 extends RapidRationalSum {

  /** Construct the sequence. */
  public A346170() {
    super(1, 1, 4, k -> new Q(Z.ONE.shiftLeft(Functions.PRIME_PI.l(k)), Functions.FACTORIAL.z(k)));
  }
}
