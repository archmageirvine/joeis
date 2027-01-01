package irvine.oeis.a372;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A372355 Array read by upward antidiagonals: A(n,k) = A372285(1+n, k)-A372285(n, k), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A372355 extends Sequence1 {

  private final Sequence mSource;
  private Z[] mPrevious = new Z[0];
  private int mK = 0;

  protected A372355(final Sequence source) {
    mSource = source;
  }

  /** Construct the sequence. */
  public A372355() {
    this(new A372285());
  }

  @Override
  public Z next() {
    if (mK == mPrevious.length) {
      mPrevious = Arrays.copyOf(mPrevious, mK + 1);
      mPrevious[mK] = mSource.next();
      mK = 0;
    }
    final Z old = mPrevious[mK];
    mPrevious[mK] = mSource.next();
    final Z diff = mPrevious[mK].subtract(old);
    ++mK;
    return diff;
  }
}
