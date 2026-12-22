package irvine.oeis.a295;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A295556 a(n) = 0 for n &lt;= 1; thereafter a(n) = a(floor(n/2)) + a(ceiling(n/2)) + floor(n/2) if n not congruent to 0 mod 4, a(n) = a(n/2-1) + a(n/2+1) + n/2 if n == 0 (mod 4).
 * @author Gregory Morse
 */
public class A295556 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A295556() {
    super(0, new long[] {0, 0}, (n, a) -> (n & 3) == 0 ? a.apply(n / 2 - 1).add(a.apply(n / 2 + 1))
            .add(n / 2) : a.apply(n / 2).add(a.apply((n + 1) / 2)).add(n / 2));
  }
}
