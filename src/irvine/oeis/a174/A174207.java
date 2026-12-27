package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A174207 Depleted stream of the natural numbers written in base 2: delete even occurrences of digit 0 and odd occurrences of digit 1.
 * @author Gregory Morse
 */
public class A174207 extends AbstractSequence {

  private final int[] mSeen = new int[2];
  private long mN = 0;
  private String mBits = "";
  private int mPosition = 0;

  /** Construct the sequence. */
  public A174207() {
    super(0);
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == mBits.length()) {
        mBits = Long.toBinaryString(mN++);
        mPosition = 0;
      }
      final int d = mBits.charAt(mPosition++) - '0';
      if ((++mSeen[d] & 1) == (d == 0 ? 1 : 0)) {
        return Z.valueOf(d);
      }
    }
  }
}
