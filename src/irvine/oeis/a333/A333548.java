package irvine.oeis.a333;

import irvine.oeis.a187.A187921;

/**
 * A333548 Numbers k such that A005132(k-1) = k.
 * @author Gregory Morse
 */
public class A333548 extends A187921 {

  @Override
  protected boolean accept(final long k, final long prev, final long current) {
    return prev == k;
  }
}
