package irvine.oeis.a026;

import irvine.oeis.recur.GreedySquareSumSequence;

/**
 * A026467 a(n) = least positive integer &gt; a(n-1) and not a(i)^2 + a(j)^2 for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026467 extends GreedySquareSumSequence {

  /** Construct the sequence. */
  public A026467() {
    super(2, 3, 2, false);
  }
}
