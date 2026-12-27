package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * Recaman-type walks with a choice of moves depending on earlier visits.
 * @author Gregory Morse
 */
public abstract class RecamanWalk extends AbstractSequence {

  private final LongDynamicBooleanArray mSeen = new LongDynamicBooleanArray();
  private long mN;
  private long mValue;
  private boolean mFirst = true;

  /**
   * Construct a walk.
   * @param offset initial index
   * @param initial initial term
   */
  protected RecamanWalk(final int offset, final long initial) {
    super(offset);
    mN = offset;
    mValue = initial;
  }

  /**
   * Test a possible destination.
   * @param t destination
   * @return true for an unvisited positive integer
   */
  protected boolean available(final long t) {
    return t > 0 && !mSeen.isSet(t);
  }

  /**
   * Choose the next destination.
   * @param n index
   * @param x current position
   * @return destination
   */
  protected abstract long step(final long n, final long x);

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      mValue = step(++mN, mValue);
    }
    mSeen.set(mValue);
    return Z.valueOf(mValue);
  }
}
