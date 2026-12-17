package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026426 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j) for 1&lt;=i&lt;=j&lt;=n, n &gt;= 2.
 * @author Sean A. Irvine
 */
public class A026426 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026426() {
    super(2, 4, 0, true);
  }
}
