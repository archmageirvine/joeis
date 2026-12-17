package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026505 a(n) is the least positive integer &gt; a(n-1) and not a(j)*a(k) + a(k)*a(i) + a(i)*a(j) for 1 &lt;= i &lt; j &lt; k &lt;= n.
 * @author Sean A. Irvine
 */
public class A026505 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026505() {
    super((x, y, z) -> x.add(y).multiply(z).add(x.multiply(y)), true, 1, 3);
  }
}
