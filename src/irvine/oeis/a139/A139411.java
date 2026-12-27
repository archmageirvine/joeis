package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a105.A105327;

/**
 * A139411 Numbers n such that pi(n)=10^pi(d_1)+10^pi(d_2)+...+10^pi(d_k) where d_1d_2...d_k is the decimal expansion of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A139411 extends A105327 {

  /** Construct the sequence. */
  public A139411() {
    // pi(10^6) > 7 * 10^4, and pi(n) > n/log(n) thereafter.
    super(1000000, d -> Z.TEN.pow(Functions.PRIME_PI.i(d)).intValueExact());
  }
}
