package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A256263 Triangle read by rows: T(j,k) = 2*k-1 if k is a power of 2, otherwise, between positions that are powers of 2 we have the initial terms of A016969, with j&gt;=0, 1&lt;=k&lt;=A011782(j) and T(0,1) = 0.
 * @author Gregory Morse
 */
public class A256263 extends Sequence0 {

  private long mLength;
  private long mK;

  @Override
  public Z next() {
    if (mLength == 0) {
      mLength = 1;
      return Z.ZERO;
    }
    if (++mK > mLength) {
      mLength *= 2;
      mK = 1;
    }
    final long d = mK - Long.highestOneBit(mK);
    return d == 0 ? Z.valueOf(2 * mK - 1) : Z.valueOf(6 * d - 1);
  }
}
