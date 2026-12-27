package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A336334 Decimal expansion of Sum_{n&gt;=1} phi(n)/n!, where phi(n) is the Euler totient function A000010.
 * @author Gregory Morse
 */
public class A336334 extends RapidRationalSum {

  /** Construct the sequence. */
  public A336334() {
    super(1, 1, 2, k -> new Q(Functions.PHI.z(k), Functions.FACTORIAL.z(k)));
  }
}
