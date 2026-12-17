package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DigitSumFixedPoints;

/**
 * A097641 Numbers n such that n=d_1^pi(d_1)+d_2^pi(d_2)+...+d_k^pi(d_k) where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A097641 extends DigitSumFixedPoints {

  /** Construct the sequence. */
  public A097641() {
    super(1, 1, d -> Z.valueOf(d).pow(Functions.PRIME_PI.i(d)).intValueExact(), false);
  }
}
