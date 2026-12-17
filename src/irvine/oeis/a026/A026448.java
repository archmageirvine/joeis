package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026448 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)+2 for i&lt;=1&lt;=j&lt;=n.
 * @author Sean A. Irvine
 */
public class A026448 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026448() {
    super(1, 2, 2, true);
  }
}
