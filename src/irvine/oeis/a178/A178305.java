package irvine.oeis.a178;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A178305 a(0)=0, a(1)=a(2)=1 and a(3*k)=a(k), a(3*k+1) = a(3*k+2) = 2*a(k) for k &gt;= 1.
 * @author Gregory Morse
 */
public class A178305 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A178305() {
    super(0, new long[] {0, 1, 1},
          (n, a) -> n % 3 == 0 ? a.apply(n / 3) : a.apply(n / 3).multiply2());
  }
}
