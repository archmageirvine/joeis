package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import java.util.ArrayList;
import java.util.List;

/**
 * A160708 Convolution triangle by rows, row sums = the Robbins sequence, A005130 starting with offset 1.
 * @author Gregory Morse
 */
public class A160708 extends BaseTriangle {
  private final A160707 mSource = new A160707();
  private final List<Z> mRoot = new ArrayList<>();

  /** Construct the sequence. */
  public A160708() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mRoot.size() < n) {
      mRoot.add(mSource.next());
    }
    return mRoot.get(k - 1).multiply(mRoot.get(n - k));
  }
}
