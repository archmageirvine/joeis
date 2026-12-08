package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.a003.A003266;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;
import irvine.oeis.triangle.Triangle;

/**
 * A305695 Triangle T(n,k) read by rows: fibonomial coefficients sums triangle.
 * @author Gregory Morse
 */
public class A305695 extends Triangle {

  private final Triangle mFibonomial = new ProductRatioTriangle(MemorySequence.cachedSequence(new A003266()));

  @Override
  protected Z compute(final int n, final int k) {
    return get(n - 1, k).add(mFibonomial.get(n + 1, k + 1));
  }
}
