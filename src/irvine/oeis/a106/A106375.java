package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.tree.UniformDepthBinaryTrees;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A106375 Triangle read by rows: T(n,k) is the number of binary trees (each vertex has 0, or 1 left, or 1 right, or 2 children) with k edges and all leaves at level n.
 * @author Gregory Morse
 */
public class A106375 extends BaseTriangle {
  private final UniformDepthBinaryTrees mCounts = new UniformDepthBinaryTrees();

  /** Construct the sequence. */
  public A106375() {
    super(1, 1, 1, n -> Z.ONE.shiftLeft(n + 2).subtract(2).intValueExact());
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
