package irvine.oeis.a135;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A135689 a(n) = a(n-2) - (a(floor(n/2)) - a(abs(floor(n/2) - 1))) if (n mod 2 = 0), otherwise a(n-1) - (a(abs(floor(n/2) - 2)) - a(abs(floor(n/2) - 3))).
 * @author Gregory Morse
 */
public class A135689 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A135689() {
    super(0, new long[] {0, 1, -1, -2}, (n, a) -> (n & 1) == 0 ? a.apply(n - 2).subtract(a.apply(n / 2)
            .subtract(a.apply(n / 2 - 1)).multiply(1)) : a.apply(n - 1)
            .subtract(a.apply(Math.abs(n / 2 - 2)).subtract(a.apply(Math.abs(n / 2 - 3))).multiply(1)));
  }
}
