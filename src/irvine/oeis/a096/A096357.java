package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.a091.A091507;

/**
 * A096357 Lcm[{ad(n)}], i.e. the least common multiple of the anti-divisors of n.
 * @author Gregory Morse
 */
public class A096357 extends A091507 {

  /** Construct the sequence. */
  public A096357() {
    super(Z::lcm);
  }
}
