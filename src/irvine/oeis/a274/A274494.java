package irvine.oeis.a274;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A274494 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k as the length of the longest initial sequence of the form UHUH...  (n&gt;=2, 1&lt;=k&lt;=2*floor(n/2)).
 * @author Gregory Morse
 */
public class A274494 extends BargraphTriangle {

  /** Construct the sequence. */
  public A274494() {
    super(2, 1, (s, t, h, n, k) -> {
      // The first up step is implicit. Once the alternation breaks, k stays below n.
      final int len = Math.max(1, k);
      final boolean alternating = (n & 1) == 0 ? t == Step.UP : s == Step.UP && t != Step.UP;
      return len == n && alternating ? len + 1 : len;
    });
  }
}
