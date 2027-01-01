package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A363770 Integers k such that the number of binary partitions of k is not a sum of three squares.
 * @author Gregory Morse
 */
public class A363770 extends Sequence1 {

  private final A363769 mEven = new A363769();
  private Z mNext;

  @Override
  public Z next() {
    if (mNext == null) {
      final Z n = mEven.next().multiply2();
      mNext = n.add(1);
      return n;
    }
    final Z n = mNext;
    mNext = null;
    return n;
  }
}
