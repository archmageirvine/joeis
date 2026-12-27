package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A335763 Decimal expansion of Sum_{k&gt;=1} sigma_2(k)/2^k where sigma_2(k) is the sum of squares of divisors of k (A001157).
 * @author Gregory Morse
 */
public class A335763 extends RapidRationalSum {

  /** Construct the sequence. */
  public A335763() {
    super(1, 1, 4, k -> new Q(Functions.SIGMA.z(2, k), Z.ONE.shiftLeft(k)));
  }
}
