package irvine.oeis.a026;

import irvine.oeis.recur.GreedySquareSumSequence;

/**
 * A026466 a(1) = 1; for n &gt; 1, a(n) = least positive integer &gt; a(n-1) and not a(i)^2 + a(j)^2 for 1&lt;=i&lt;j&lt;=n-1.
 * @author Sean A. Irvine
 */
public class A026466 extends GreedySquareSumSequence {

  /** Construct the sequence. */
  public A026466() {
    super(1, 3, 2, false);
  }
}
