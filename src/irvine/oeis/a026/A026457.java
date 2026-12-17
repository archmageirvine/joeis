package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026457 a(n) = least positive integer &lt; a(n-1) and not a(i)*a(j)-2 for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026457 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026457() {
    super(2, 4, -2, false);
  }
}
