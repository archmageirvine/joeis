package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000108;

/**
 * A279205 Length of second run of 1's in binary representation of Catalan(n).
 * @author Gregory Morse
 */
public class A279205 extends Sequence0 {

  private final A000108 mCatalan = new A000108();
  private final int mRun;

  protected A279205(final int run) {
    mRun = run;
  }

  /** Construct the sequence. */
  public A279205() {
    this(2);
  }

  @Override
  public Z next() {
    final Z c = mCatalan.next();
    int k = c.bitLength() - 1;
    for (int j = 0; j < mRun && k >= 0; ++j) {
      while (k >= 0 && c.testBit(k) == ((j & 1) == 0)) {
        --k;
      }
    }
    final int start = k;
    while (k >= 0 && c.testBit(k) == ((mRun & 1) == 0)) {
      --k;
    }
    return Z.valueOf(start - k);
  }
}
