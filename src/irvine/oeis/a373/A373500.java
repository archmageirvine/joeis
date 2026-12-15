package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.Sequence0;

/**
 * A373500 Number of (binary) heaps of length 2n whose element set equals [n].
 * @author Gregory Morse
 */
public class A373500 extends Sequence0 {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mHeaps.onto(2 * mN, mN);
  }
}
