package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026452 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for i&lt;=1&lt;=j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026452 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026452() {
    super(3, 4, 2, true);
  }
}
