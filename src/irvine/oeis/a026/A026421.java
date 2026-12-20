package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026421 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j) for 1&lt;=i&lt;j&lt;=n, with initial terms 3,4.
 * @author Sean A. Irvine
 */
public class A026421 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026421() {
    super(3, 4, 0, false);
  }
}
