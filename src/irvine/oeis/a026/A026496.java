package irvine.oeis.a026;

import irvine.oeis.recur.GreedySquareSumSequence;

/**
 * A026496 a(n) = least positive integer &gt; a(n-1) and not a(i)^2 + a(j)^2 + a(k)^2 for 1&lt;=i&lt;=j&lt;=k&lt;=n.
 * @author Sean A. Irvine
 */
public class A026496 extends GreedySquareSumSequence {

  /** Construct the sequence. */
  public A026496() {
    super(1, 2, 3, true);
  }
}
