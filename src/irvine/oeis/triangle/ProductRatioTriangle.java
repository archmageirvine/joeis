package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * An integer triangle with entries <code>c(n)/(c(k)*c(n-k))</code>.
 * @author Gregory Morse
 */
public class ProductRatioTriangle extends Triangle {

  private final MemorySequence mProducts;

  /**
   * Construct the ratios of the supplied cumulative products.
   * @param products cumulative products with <code>c(0) = 1</code> and integral ratios
   */
  public ProductRatioTriangle(final MemorySequence products) {
    mProducts = products;
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : mProducts.a(n).divide(mProducts.a(k).multiply(mProducts.a(n - k)));
  }
}
