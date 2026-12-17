package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026458 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)-2 for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026458 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026458() {
    super(3, 4, -2, false);
  }
}
