package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026453 a(n) = least positive integer &gt; a(n-1) and not equal to a(i)*a(j)-2 for 1&lt;=i&lt;j&lt;=n-1.
 * @author Sean A. Irvine
 */
public class A026453 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026453() {
    super(1, 2, -2, false);
  }
}
