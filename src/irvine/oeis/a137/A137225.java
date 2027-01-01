package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A137225 Triangle T(k,q) of minimal q-Niven numbers: smallest number such that the sum of its digits in base q equals k, 2&lt;=q&lt;=k+1.
 * @author Gregory Morse
 */
public class A137225 extends Triangle {

  /** Construct the sequence. */
  public A137225() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Pack the largest possible digits into the least significant places.
    return Z.valueOf(k + 2).pow((n + 1) / (k + 1)).multiply(1 + (n + 1) % (k + 1)).subtract(1);
  }
}
