package irvine.oeis.a226;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A226723 Positions of the numbers 3^n, for n &gt;= 1, in the joint ranking of all the numbers 2^h, 3^k, 5^k, for h &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A226723 extends PowerRankSequence {

  /** Construct the sequence. */
  public A226723() {
    super(1, 0, 1, 3, 2, 5);
  }
}
