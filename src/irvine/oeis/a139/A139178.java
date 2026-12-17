package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.oeis.DigitSumFixedPoints;

/**
 * A139178 Numbers n such that n=(pi(d_1)+pi(d_1!)+pi(d_1!!))+...+ (pi(d_k)+pi(d_k!)+pi(d_k!!)) where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A139178 extends DigitSumFixedPoints {

  /** Construct the sequence. */
  public A139178() {
    super(1, 1, d -> Functions.PRIME_PI.i(d) + Functions.PRIME_PI.i(Functions.FACTORIAL.i(d)) + Functions.PRIME_PI.i(Functions.MULTIFACTORIAL.i(d)), false);
  }
}
