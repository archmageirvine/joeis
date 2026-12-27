package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A174205 Write natural numbers in base 2 as a stream of digits. Moving left to right, delete odd occurrences of digit 0 and 1.
 * @author Gregory Morse
 */
public class A174205 extends AbstractSequence {

  private final int[] mSeen = new int[2];
  private long mN = 0;
  private String mBits = "";
  private int mPosition = 0;

  /** Construct the sequence. */
  public A174205() {
    super(1);
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == mBits.length()) {
        mBits = Long.toBinaryString(mN++);
        mPosition = 0;
      }
      final int d = mBits.charAt(mPosition++) - '0';
      if ((++mSeen[d] & 1) == (d == 0 ? 0 : 0)) {
        return Z.valueOf(d);
      }
    }
  }
}
