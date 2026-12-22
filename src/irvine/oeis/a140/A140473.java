package irvine.oeis.a140;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A140473 a(n) = a(floor(2*n/3)) + a(floor(n/3)), a(0) = 0, a(1) = 1.
 * @author Gregory Morse
 */
public class A140473 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A140473() {
    super(0, new long[] {0, 1}, (n, a) -> a.apply(2 * n / 3).add(a.apply(n / 3)));
  }
}
