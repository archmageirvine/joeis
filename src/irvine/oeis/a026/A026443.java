package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026443 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for 1&lt;=i&lt;j&lt;=n, with initial terms 1,2.
 * @author Sean A. Irvine
 */
public class A026443 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026443() {
    super(1, 2, 2, false);
  }
}
