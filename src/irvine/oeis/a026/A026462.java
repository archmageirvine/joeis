package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026462 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-2 for 1&lt;=i&lt;=j&lt;=n, n &gt;= 2.
 * @author Sean A. Irvine
 */
public class A026462 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026462() {
    super(1, 4, -2, true);
  }
}
