package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026450 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for i&lt;=1&lt;=j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026450 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026450() {
    super(2, 3, 2, true);
  }
}
