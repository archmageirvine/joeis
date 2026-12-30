package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A345352 The binary expansion of a(n) is obtained by left-padding the binary expansion of n with 0's so that it has 2^k digits for some k &gt; 0 as small as possible and then reversing the first half and the second half of this binary expansion.
 * @author Gregory Morse
 */
public class A345352 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    final int half = Integer.highestOneBit(Math.max(1, Long.SIZE - Long.numberOfLeadingZeros(n) - 1));
    final long reversed = Long.reverse(n) >>> (Long.SIZE - 2 * half);
    return Z.valueOf((reversed >>> half) | ((reversed & ((1L << half) - 1)) << half));
  }
}
