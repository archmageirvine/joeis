package irvine.oeis.a330;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A330500 a(n) = a(n-1) + a(floor(n/3)), a(1) = a(2) = 1.
 * @author Gregory Morse
 */
public class A330500 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A330500() {
    super(1, new long[] {1, 1}, (n, a) -> a.apply(n - 1).add(a.apply(n / 3)));
  }
}
