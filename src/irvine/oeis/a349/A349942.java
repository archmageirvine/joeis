package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.SumRepresentationSequence;

/**
 * A349942 Number of ways to write n as a^4 + b^2 + (c^4 + d^2)/25 with a,b,c,d nonnegative integers.
 * @author Gregory Morse
 */
public class A349942 extends Sequence0 {

  private final DirectSequence mPairs = DirectSequence.create(0, new SumRepresentationSequence(0, k -> k.pow(4), Z::square));
  private final int mScale;
  private int mN = -1;

  protected A349942(final int scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A349942() {
    this(25);
  }

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Z ways = mPairs.a(k);
      if (!ways.isZero()) {
        count = count.add(ways.multiply(mPairs.a(Math.multiplyExact(mScale, mN - k))));
      }
    }
    return count;
  }
}
