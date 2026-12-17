package irvine.oeis.a026;

import irvine.oeis.recur.GreedySquareSumSequence;

/**
 * A026468 a(1) = 1, a(2) = 2; for n &gt;= 3, a(n) = least positive integer &gt; a(n-1) and not a(i)^2 + a(j)^2 for 1&lt;=i&lt;=j&lt;=n-1.
 * @author Sean A. Irvine
 */
public class A026468 extends GreedySquareSumSequence {

  /** Construct the sequence. */
  public A026468() {
    super(1, 2, 2, true);
  }
}
