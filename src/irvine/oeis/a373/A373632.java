package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.Sequence0;

/**
 * A373632 Number of (binary) heaps where n is the sum of their length and the size of the element set [k].
 * @author Gregory Morse
 */
public class A373632 extends Sequence0 {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z res = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      res = res.add(mHeaps.onto(mN - k, k));
    }
    return res;
  }
}
