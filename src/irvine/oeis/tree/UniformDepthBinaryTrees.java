package irvine.oeis.tree;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Ordered binary trees whose leaves are all at one depth.
 * @author Gregory Morse
 */
public final class UniformDepthBinaryTrees extends MemoryFunctionInt2<Z> {

  @Override
  protected Z compute(final int height, final int edges) {
    if (height == 0) {
      return edges == 0 ? Z.ONE : Z.ZERO;
    }
    if (edges < height || Long.SIZE - Long.numberOfLeadingZeros(edges + 1L) > height + 1) {
      return Z.ZERO;
    }
    // A single child can be attached on either side. Two children use
    // two edges and are ordered.
    Z sum = get(height - 1, edges - 1).multiply2();
    for (int k = 0; k <= edges - 2; ++k) {
      sum = sum.add(get(height - 1, k).multiply(get(height - 1, edges - 2 - k)));
    }
    return sum;
  }
}
