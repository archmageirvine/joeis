package irvine.oeis.a049;

import irvine.math.q.Q;
import irvine.oeis.a002.A002854;

/**
 * A049313 Switching classes of tournaments on n nodes.
 * @author Gregory Morse
 */
public class A049313 extends A002854 {

  @Override
  protected Q m(final int[] j) {
    // Only permutations with the same 2-adic valuation for every cycle length contribute.
    int level = 0;
    for (int k = 1; k < j.length; ++k) {
      if (j[k] != 0) {
        final int bit = Integer.lowestOneBit(k);
        if (level != 0 && level != bit) {
          return Q.ZERO;
        }
        level = bit;
      }
    }
    return super.m(j);
  }
}
