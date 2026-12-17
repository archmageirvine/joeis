package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026431 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-1 for 1&lt;=i&lt;j&lt;=n, with initial terms 1,2.
 * @author Sean A. Irvine
 */
public class A026431 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026431() {
    super(1, 2, -1, false);
  }
}
