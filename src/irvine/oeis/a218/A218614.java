package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A218614 a(n) = binary code (shown here in decimal) of the position of natural number n in the beanstalk-tree A218778.
 * @author Gregory Morse
 */
public class A218614 extends Sequence1 {

  private final boolean mMirror;
  private final boolean mCompact;
  private long mN = 0;

  protected A218614(final boolean mirror, final boolean compact) {
    mMirror = mirror;
    mCompact = compact;
  }

  /** Construct the sequence. */
  public A218614() {
    this(false, false);
  }

  @Override
  public Z next() {
    ++mN;
    // In the compact tree insert the parent of the pair (2n, 2n+1).
    long k = mCompact ? 2 * mN - Long.bitCount(mN) : mN;
    // The first step from the root is the least significant bit.
    Z path = Z.ONE;
    while (k > 1) {
      path = path.multiply2();
      if (((k & 1) != 0) != mMirror) {
        path = path.add(1);
      }
      k -= Long.bitCount(k);
    }
    return path;
  }
}
