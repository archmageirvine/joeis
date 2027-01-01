package irvine.oeis.a384;

import irvine.math.z.Z;

/**
 * A384246 Triangle in which the n-th row gives the numbers from 1 to n whose largest divisor that is an infinitary divisor of n is 1.
 * @author Gregory Morse
 */
public class A384246 extends A384245 {

  @Override
  protected Z select(final long k, final Z d) {
    return d.isOne() ? Z.valueOf(k) : null;
  }
}
