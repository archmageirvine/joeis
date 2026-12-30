package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A125974 Function whose restriction to A014486 induces signature-permutation A125976.
 * @author Gregory Morse
 */
public class A125974 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  /**
   * Apply the run transformation (Kreweras' involution on Dyck words).
   * @param n input word
   * @return transformed word
   */
  public static Z transform(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    final int[] runs = new int[n.bitLength()];
    int last = 0;
    for (int k = runs.length - 1; k >= 0; --k) {
      if (k + 1 < runs.length && n.testBit(k) != n.testBit(k + 1)) {
        ++last;
      }
      ++runs[last];
    }
    // Read the even and odd runs separately, in reverse order.
    int i = last & ~1;
    int j = (last & 1) == 1 ? last : last - 1;
    boolean bit = n.isOdd();
    Z result = Z.ZERO;
    for (int k = 0; i >= 0 || j >= 0; ++k) {
      if (bit) {
        result = result.setBit(k);
      }
      if (i >= 0 && --runs[i] == 0) {
        i -= 2;
        if (i >= 0) {
          continue;
        }
      }
      final int t = i;
      i = j;
      j = t;
      bit = !bit;
    }
    return result;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return transform(mN);
  }
}
