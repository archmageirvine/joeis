package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A060246 Triangle whose rows are the degrees of the irreducible representations of the groups PSL(2,p) as p runs through the primes.
 * @author Gregory Morse
 */
public class A060246 extends Sequence1 {

  private final Sequence mOrders;
  private long mQ = 0;
  private long mK = 0;
  private long mLength = 0;
  private long mSteinberg = 0;

  A060246(final Sequence orders) {
    mOrders = orders;
  }

  /** Construct the sequence. */
  public A060246() {
    this(new A000040());
  }

  @Override
  public Z next() {
    if (++mK >= mLength) {
      mQ = mOrders.next().longValueExact();
      final boolean even = (mQ & 1) == 0;
      mLength = even ? mQ + 1 : (mQ + 5) / 2;
      // The character of degree q follows the trivial, exceptional and degree q-1 characters.
      mSteinberg = even ? 1 + mQ / 2 : 3 + mQ / 4;
      mK = 0;
      return Z.ONE;
    }
    if ((mQ & 1) != 0 && mK <= 2) {
      return Z.valueOf((mQ & 3) == 1 ? (mQ + 1) / 2 : (mQ - 1) / 2);
    }
    return Z.valueOf(mQ + Long.compare(mK, mSteinberg));
  }
}
