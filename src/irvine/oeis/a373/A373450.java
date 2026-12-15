package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.Sequence0;

/**
 * A373450 Number of (binary) heaps of length n whose element set is a subset of [n].
 * @author Gregory Morse
 */
public class A373450 extends Sequence0 {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mHeaps.get(mN, mN);
  }
}
