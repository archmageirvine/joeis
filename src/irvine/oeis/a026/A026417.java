package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026417 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j) for 1&lt;=i&lt;j&lt;=n, with initial terms 1,3.
 * @author Sean A. Irvine
 */
public class A026417 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026417() {
    super(1, 3, 0, false);
  }
}
