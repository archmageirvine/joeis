package irvine.oeis.a294;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A294456 a(1)=0, a(2)=1; thereafter a(n) = a(floor(n/2)) + a(ceiling(n/2)) + 2.
 * @author Gregory Morse
 */
public class A294456 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A294456() {
    super(1, new long[] {0, 1}, (n, a) -> a.apply(n / 2).add(a.apply((n + 1) / 2)).add(2));
  }
}
