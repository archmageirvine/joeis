package irvine.oeis.a223;

import irvine.oeis.a222.A222810;

/**
 * A223082 Number of n-digit numbers N with distinct digits such that N divides the reversal of N.
 * @author Gregory Morse
 */
public class A223082 extends A222810 {

  @Override
  protected boolean accept(final long n, final long reverse) {
    return reverse % n == 0;
  }
}
