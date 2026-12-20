package irvine.oeis.a016;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007448;
import irvine.util.array.DynamicArray;

/**
 * A016046 First occurrence of exactly n identical terms in A007448.
 * @author Sean A. Irvine
 */
public class A016046 extends Sequence1 {

  private final A007448 mSource = new A007448();

  private final DynamicArray<Z> mFirst = new DynamicArray<>();
  private int mN = 0;
  private Z mStart = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    while (mFirst.get(mN) == null) {
      final Z value = mSource.a(mStart);
      final Z end = mSource.endOfRun(mStart).add(1);
      final int c = end.subtract(mStart).intValueExact();
      if (mFirst.get(c) == null) {
        mFirst.set(c, value);
      }
      mStart = end;
    }
    return mFirst.get(mN);
  }
}
