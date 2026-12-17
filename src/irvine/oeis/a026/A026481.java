package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026481 a(n) = least positive integer &gt; a(n-1) and not a(i)*a(j)*a(k) for 1&lt;=i&lt;j&lt;k&lt;n.
 * @author Sean A. Irvine
 */
public class A026481 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026481() {
    super((x, y, z) -> x.multiply(y).multiply(z), true, 1, 3);
  }
}
