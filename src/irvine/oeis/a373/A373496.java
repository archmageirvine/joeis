package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.Sequence0;

/**
 * A373496 Number of (binary) heaps with element set [n] and length n+1.
 * @author Gregory Morse
 */
public class A373496 extends Sequence0 {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mHeaps.onto(mN + 1, mN);
  }
}
