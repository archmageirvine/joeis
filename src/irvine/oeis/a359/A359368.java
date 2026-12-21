package irvine.oeis.a359;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A359368 Sequence begins 1, 1, 1; for even n &gt; 3, a(n) = a(n/2 - 1) + a(n/2 + 1); for odd n &gt; 3, a(n) = -a((n-1)/2).
 * @author Gregory Morse
 */
public class A359368 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A359368() {
    super(1, new long[] {1, 1, 1}, (n, a) -> (n & 1) == 0 ? a.apply(n / 2 - 1)
            .add(a.apply(n / 2 + 1)) : a.apply(n / 2).negate());
  }
}
