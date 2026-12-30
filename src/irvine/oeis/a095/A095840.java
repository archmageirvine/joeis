package irvine.oeis.a095;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000961;

/**
 * A095840 Number of ways to write the n-th prime power as sum of two prime powers.
 * @author Gregory Morse
 */
public class A095840 extends A000961 {

  private final BitSet mPowers = new BitSet();

  @Override
  public Z next() {
    final int n = super.next().intValueExact();
    mPowers.set(n);
    int count = 0;
    for (int k = mPowers.nextSetBit(1); k <= n / 2; k = mPowers.nextSetBit(k + 1)) {
      if (mPowers.get(n - k)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
