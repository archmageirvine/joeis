package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026447 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for 1&lt;=i&lt;j&lt;=n, with initial terms 3,4.
 * @author Sean A. Irvine
 */
public class A026447 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026447() {
    super(3, 4, 2, false);
  }
}
