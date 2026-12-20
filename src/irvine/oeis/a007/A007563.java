package irvine.oeis.a007;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A007563 Number of rooted connected graphs where every block is a complete graph.
 * @author Sean A. Irvine
 */
public class A007563 extends Sequence0 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  // The block at the root is a nonempty multiset of rooted structures;
  // the root carries a multiset of such blocks.
  private final EulerTransform mBlocks = new EulerTransform(1) {
    @Override
    protected Z advance() {
      return mTerms.get(mN);
    }
  };
  private final EulerTransform mTrees = new EulerTransform(0, mBlocks, 1);

  @Override
  public Z next() {
    final Z t = mTerms.isEmpty() ? Z.ZERO : mTrees.next();
    mTerms.add(t);
    return t;
  }
}
