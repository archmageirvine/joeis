package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026427 a(n) = least positive integer &gt; a(n-1) and not equal to a(i)*a(j) for 1&lt;=i&lt;=j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026427 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026427() {
    super(3, 4, 0, true);
  }
}
