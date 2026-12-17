package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026480 a(1) = 1, a(2) = 2, a(3) = 4, and for n &gt; 3, a(n) is the least positive integer &gt; a(n-1) not of form a(i)*a(j)*a(k) for 1 &lt;= i &lt;= j &lt;= k &lt; n.
 * @author Sean A. Irvine
 */
public class A026480 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026480() {
    super((x, y, z) -> x.multiply(y).multiply(z), false, 1, 2, 4);
  }
}
