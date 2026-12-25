package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A189232 Triangle read by rows: Number of crossing set partitions of {1,2,...,n} into k blocks.
 * @author Gregory Morse
 */
public class A189232 extends Triangle {

  /** Construct the sequence. */
  public A189232() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return Functions.STIRLING2.z(n + 1L, k + 1L)
      .subtract(Binomial.binomial(n + 1L, k).multiply(Binomial.binomial(n + 1L, k + 1L)).divide(n + 1L));
  }
}
