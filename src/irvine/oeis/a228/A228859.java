package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.a001.A001832;
import irvine.oeis.transform.BellMatrixTransformSequence;
import irvine.oeis.triangle.BaseTriangle;
import java.util.ArrayList;

/**
 * A228859 Triangular array read by rows. T(n,k) is the number of labeled bipartite graphs on n nodes having exactly k connected components; n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A228859 extends BaseTriangle {
  private final A001832 mConnected = new A001832();
  private final ArrayList<Z> mCounts = new ArrayList<>();
  private final BellMatrixTransformSequence mMatrix = new BellMatrixTransformSequence(mCounts);

  /** Construct the sequence. */
  public A228859() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mCounts.size() < n) {
      mCounts.add(mConnected.next());
    }
    return mMatrix.get(n, k);
  }
}
