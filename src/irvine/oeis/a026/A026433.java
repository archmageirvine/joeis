package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026433 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-1 for 1&lt;=i&lt;j&lt;=n, with initial terms 2,3.
 * @author Sean A. Irvine
 */
public class A026433 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026433() {
    super(2, 3, -1, false);
  }
}
