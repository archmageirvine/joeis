package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A290386 Increasing sequence a(n)&gt;a(n-1) where a(n)=smallest integer not yet in the sequence with no digits shared with the previous term a(n-1), no repeated digits, and no 0-digit allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A290386 extends FiniteSequence {

  private int mLast;
  private int mPrevious;
  private final boolean mOne;
  private final boolean mTwo;

  protected A290386(final boolean one, final boolean two) {
    super(1, FINITE, new Z[0]);
    mOne = one;
    mTwo = two;
    for (int length = 1; length <= 9; ++length) {
      search(length, 0, 0);
    }
  }

  private void search(final int remaining, final int value, final int used) {
    if (remaining == 0) {
      if ((!mOne || (mLast & used) == 0) && (!mTwo || (mPrevious & used) == 0)) {
        add(Z.valueOf(value));
        mPrevious = mLast;
        mLast = used;
      }
    } else {
      for (int d = 1; d <= 9; ++d) {
        if ((used & (1 << d)) == 0) {
          search(remaining - 1, 10 * value + d, used | (1 << d));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A290386() {
    this(true, false);
  }
}
