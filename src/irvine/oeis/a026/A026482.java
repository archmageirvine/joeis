package irvine.oeis.a026;

import irvine.oeis.recur.GreedyTripleSequence;

/**
 * A026482 a(n) = least positive integer &gt; a(n-1) and not equal to a(i)*a(j)*a(k) for 1&lt;=i&lt;=j&lt;=k&lt;n.
 * @author Sean A. Irvine
 */
public class A026482 extends GreedyTripleSequence {

  /** Construct the sequence. */
  public A026482() {
    super((x, y, z) -> x.multiply(y).multiply(z), false, 1, 3);
  }
}
