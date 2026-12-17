package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026449 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for i&lt;=1&lt;=j&lt;=n, n &gt;= 2/.
 * @author Sean A. Irvine
 */
public class A026449 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026449() {
    super(1, 3, 2, true);
  }
}
