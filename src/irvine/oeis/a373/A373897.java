package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.Sequence0;

/**
 * A373897 Number of (binary) heaps of length n-k whose element set equals [k], where k is chosen so as to maximize this number.
 * @author Gregory Morse
 */
public class A373897 extends Sequence0 {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z res = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      res = res.max(mHeaps.onto(mN - k, k));
    }
    return res;
  }
}
