package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A196776 Triangle T(n,k) gives the number of ordered partitions of an n set into k odd-sized blocks.
 * @author Gregory Morse
 */
public class A196776 extends Triangle {

  /** Construct the sequence. */
  public A196776() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final long m = k + 1L;
    if (n == k) {
      return Functions.FACTORIAL.z(m);
    }
    return n < 2 ? Z.ZERO : get(n - 2, k).multiply(m * m).add(get(n - 2, k - 2).multiply(m * k));
  }
}
