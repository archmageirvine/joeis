package irvine.oeis.a026;

import irvine.oeis.recur.GreedyProductSequence;

/**
 * A026416 A 2-way classification of integers: a(1) = 1, a(2) = 2 and for n &gt; 2, a(n) is the smallest number not of the form a(i)*a(j) for 1 &lt;= i &lt; j &lt; n.
 * @author Sean A. Irvine
 */
public class A026416 extends GreedyProductSequence {

  /** Construct the sequence. */
  public A026416() {
    super(1, 2, 0, false);
  }
}
