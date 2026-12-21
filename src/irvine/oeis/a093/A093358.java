package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A093358 Decimal expansion of Sum_{n&gt;=1} 1/prime(n)^n.
 * @author Gregory Morse
 */
public class A093358 extends RapidRationalSum {

  /** Construct the sequence. */
  public A093358() {
    super(0, 1, 1, k -> new Q(1, Functions.PRIME.z(k).pow(k)));
  }
}
