package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003266;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;
import irvine.oeis.triangle.Triangle;

/**
 * A154218 Modified Fibonomial matrix.
 * @author Gregory Morse
 */
public class A154218 extends Triangle {

  private final Triangle mFibonomial = new ProductRatioTriangle(MemorySequence.cachedSequence(new A003266()));

  @Override
  protected Z compute(final int n, final int k) {
    return mFibonomial.get(n, k).multiply(Functions.FIBONACCI.z(k).multiply(Functions.FIBONACCI.z(n - k)).add(1));
  }
}
