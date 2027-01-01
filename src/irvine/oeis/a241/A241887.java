package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.array.DynamicIntArray;

/**
 * A241887 Smallest m such that A065806(m) = n.
 * @author Gregory Morse
 */
public class A241887 extends AbstractSequence {

  private final DynamicIntArray mB = new DynamicIntArray();
  private final DynamicIntArray mFirst = new DynamicIntArray();
  private int mN = 1;
  private int mK = 0;

  /** Construct the sequence. */
  public A241887() {
    super(2);
    mB.set(1, 1);
  }

  @Override
  public Z next() {
    ++mN;
    while (mFirst.get(mN) == 0) {
      // A065806 swaps b(i) and b(j), j = b(i) - b(i-1).
      // Shift indices and values by one to accommodate -1.
      final int i = Math.incrementExact(mK);
      mB.set(i + 1, i + 1);
      final int v = mB.get(i);
      final int j = v - mB.get(i - 1) + 1;
      mB.set(i, mB.get(j));
      mB.set(j, v);
      mK = i;
      if (j > 1 && mFirst.get(j) == 0) {
        mFirst.set(j, i);
      }
    }
    return Z.valueOf(mFirst.get(mN));
  }
}
