package irvine.oeis.a002;

import irvine.oeis.a178.A178963;

/**
 * A002115 Generalized Euler numbers.
 * @author Sean A. Irvine
 */
public class A002115 extends A178963 {

  @Override
  protected long coefficientIndex(final long n) {
    return Math.multiplyExact(3, n);
  }
}
