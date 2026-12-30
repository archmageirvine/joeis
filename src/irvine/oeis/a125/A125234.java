package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A125234 Triangle T(n,k) read by rows: the k-th column contains the k-fold iterated partial sum of A000566.
 * @author Gregory Morse
 */
public class A125234 extends Triangle {

  /** Construct the sequence. */
  public A125234() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.valueOf(n + 1).multiply(5L * n + 2).divide2() : get(n - 1, k).add(get(n - 1, k - 1));
  }
}
