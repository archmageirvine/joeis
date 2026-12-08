package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A338450 Numbers k such that A338338(k) and A338338(k+1) are coprime.
 * @author Gregory Morse
 */
public class A338450 extends AbstractSequence {

  /** Construct the sequence. */
  public A338450() {
    super(1);
  }

  private final Sequence mA = new A338338();
  private Z mPrevious = mA.next();
  private long mN = 0;
  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z previous = mPrevious;
      mPrevious = mA.next();
      if (previous.gcd(mPrevious).isOne()) {
        return Z.valueOf(mN);
      }
    }
  }
}
