package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A177338 Triangle read by rows: T(n,k) = 2^(n-tau(k)) mod n, where tau(.) is the number of divisors of its argument.
 * @author Gregory Morse
 */
public class A177338 extends Triangle {

  /** Construct the sequence. */
  public A177338() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.TWO.modPow(Z.valueOf(n + 1L - Functions.SIGMA0.l(k + 1L)), Z.valueOf(n + 1L));
  }
}
