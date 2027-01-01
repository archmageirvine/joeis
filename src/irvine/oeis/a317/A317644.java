package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A317644 Triangle read by rows: multiplicative version of Pascal's triangle except n-th row begins and ends with (n+1)-st prime.
 * @author Gregory Morse
 */
public class A317644 extends Triangle {

  /** Construct the sequence. */
  public A317644() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Functions.PRIME.z(n + 1) : get(n - 1, k - 1).multiply(get(n - 1, k));
  }
}
