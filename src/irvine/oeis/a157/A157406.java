package irvine.oeis.a157;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A157406 The integer partitions of n taken as digits in base n+1 and listed in the Hindenburg order.
 * @author Gregory Morse
 */
public class A157406 extends Sequence0 {

  private final boolean mReflect;
  private final Deque<Z> mRow = new ArrayDeque<>();
  private int mN = -1;

  protected A157406(final boolean reflect) {
    mReflect = reflect;
  }

  /** Construct the sequence. */
  public A157406() {
    this(false);
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final IntegerPartition ip = new IntegerPartition(++mN);
      int[] p;
      while ((p = ip.next()) != null) {
        Z value = Z.ZERO;
        for (int i = 0; i < p.length; ++i) {
          value = value.multiply(mN + 1).add(p[mReflect ? p.length - 1 - i : i]);
        }
        mRow.add(value);
      }
    }
    return mReflect ? mRow.removeLast() : mRow.removeFirst();
  }
}
