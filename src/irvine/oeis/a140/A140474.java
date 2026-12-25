package irvine.oeis.a140;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A140474 a(n) = a(n-a(n-1))+a(floor(n/8)) for n &gt;= 3, a(0) = 1, a(1) = 0, a(2) = 1.
 * @author Gregory Morse
 */
public class A140474 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A140474() {
    super(0, new long[] {1, 0, 1},
          (n, a) -> a.apply(n - a.apply(n - 1).longValueExact()).add(a.apply(n / 8)));
  }
}
