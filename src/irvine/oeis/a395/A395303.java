package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A395303 a(n) is the least k &gt; 0 such that A162439(k) = n; a(0) = 0.
 * @author Gregory Morse
 */
public class A395303 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    // Merging two equal powers of 2 never increases the length.
    // For the shortest encoding put the longest blocks first.
    Z res = Z.ZERO;
    int pos = -1;
    for (long m = ++mN; m != 0; m &= m - 1) {
      pos += Long.numberOfTrailingZeros(m) + 1;
      res = res.setBit(pos);
    }
    return res;
  }
}
