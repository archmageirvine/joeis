package irvine.oeis.a019;

import irvine.oeis.GreedySubsetPowers;

/**
 * A019511 a(n+1) (n &gt;= 1) is smallest number &gt; a(n) which is the sum of cubes of distinct earlier terms.
 * @author Sean A. Irvine
 */
public class A019511 extends GreedySubsetPowers {

  /** Construct the sequence. */
  public A019511() {
    super(0, 3, false);
  }
}
