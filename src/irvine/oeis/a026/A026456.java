package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026456 a(n) = least positive integer &lt; a(n-1) and not a(i)*a(j)-2 for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026456 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026456() {
    super(1, 4, -2, false);
  }
}
