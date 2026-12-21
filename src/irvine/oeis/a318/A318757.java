package irvine.oeis.a318;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.tree.BoundedRootedTrees;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A318757 Number A(n,k) of rooted trees with n nodes such that no more than k isomorphic subtrees extend from the same node; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A318757 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A318757() {
    super(new MemoryFunctionInt2<Z>() {
      private final BoundedRootedTrees.Table mTrees = new BoundedRootedTrees.Table();

      @Override
      protected Z compute(final int n, final int k) {
        return mTrees.count(n, k);
      }
    });
  }
}
