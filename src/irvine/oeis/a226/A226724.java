package irvine.oeis.a226;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A226724 Positions of the numbers 5^n, for n &gt;= 1, in the joint ranking of all the numbers 2^h, 3^k, 5^k, for h &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A226724 extends PowerRankSequence {

  /** Construct the sequence. */
  public A226724() {
    super(1, 0, 1, 5, 2, 3);
  }
}
