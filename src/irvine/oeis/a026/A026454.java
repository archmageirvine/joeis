package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026454 a(n) = least positive integer &gt; a(n-1) and not equal to a(i)*a(j)-2 for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026454 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026454() {
    super(1, 3, -2, false);
  }
}
