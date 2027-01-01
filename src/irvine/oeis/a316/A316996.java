package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A316996 Consider a partition of n into distinct parts with the summands written in binary notation. a(n) is the number of such partitions whose binary representation has an odd number of binary ones.
 * @author Gregory Morse
 */
public class A316996 extends Sequence0 {

  private int mN = -1;
  private Z[] mSigned = new Z[0];

  private void build(final int limit) {
    // The sign of a partition is the product of the signs of its parts.
    mSigned = new Z[limit + 1];
    Arrays.fill(mSigned, Z.ZERO);
    mSigned[0] = Z.ONE;
    for (int k = 1; k <= limit; ++k) {
      final boolean even = (Integer.bitCount(k) & 1) == 0;
      for (int n = limit; n >= k; --n) {
        mSigned[n] = even ? mSigned[n].add(mSigned[n - k]) : mSigned[n].subtract(mSigned[n - k]);
      }
    }
  }

  protected Z signed(final Z value) {
    return value.negate();
  }

  @Override
  public Z next() {
    if (++mN == mSigned.length) {
      build(mN + mN / 3);
    }
    return Functions.DISTINCT_PARTITIONS.z(mN).add(signed(mSigned[mN])).divide2();
  }
}
