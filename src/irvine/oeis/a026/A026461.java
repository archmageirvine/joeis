package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026461 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-2 for 1&lt;=i&lt;=j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026461 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026461() {
    super(2, 3, -2, true);
  }
}
