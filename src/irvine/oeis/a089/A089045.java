package irvine.oeis.a089;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A089045 a(n) = a(n-1) + (-1)^floor(n/2)*a(floor(n/2)) with a(1) = 1.
 * @author Gregory Morse
 */
public class A089045 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A089045() {
    super(1, new long[] {1}, (n, a) -> a.apply(n - 1).signedAdd((n / 2 & 1) == 0, a.apply(n / 2)));
  }
}
