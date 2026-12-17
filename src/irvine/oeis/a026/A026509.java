package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026509 a(n) = least positive integer &gt; a(n-1) and not (a(i)+a(j))^2 - a(k)^2 for 1&lt;=i&lt;j&lt;k&lt;=n.
 * @author Sean A. Irvine
 */
public class A026509 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026509() {
    super((x, y, z) -> x.add(y).square().subtract(z.square()), true, 1, 2, 4);
  }
}
