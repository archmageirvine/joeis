package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000698;

/**
 * A005416 Vertex diagrams of order 2n.
 * @author Sean A. Irvine
 */
public class A005416 extends Sequence0 {

  private final A000698 mSource = new A000698();
  private int mIndex = 0;

  @Override
  public Z next() {
    ++mIndex;
    return mSource.next().multiply(2L * mIndex - 3).abs();
  }
}
