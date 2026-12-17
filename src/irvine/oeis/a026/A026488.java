package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026488 a(n) is the least positive integer &gt; a(n-1) and not a(i)*a(j)-a(k) for 1 &lt;= i &lt;= j &lt;= k &lt;= n, where a(1) = 1.
 * @author Sean A. Irvine
 */
public class A026488 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026488() {
    super((x, y, z) -> x.multiply(y).subtract(z), false, 1, 3);
  }
}
