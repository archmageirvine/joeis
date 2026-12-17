package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026439 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-1 for 1 &lt;= i &lt;= j &lt; n, n &gt;= 2, with initial terms 2,3.
 * @author Sean A. Irvine
 */
public class A026439 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026439() {
    super(2, 3, -1, true);
  }
}
