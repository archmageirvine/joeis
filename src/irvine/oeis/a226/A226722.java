package irvine.oeis.a226;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A226722 Positions of the numbers 2^n, for n &gt;=0, in the joint ranking of all the numbers 2^h, 3^k, 5^k, for h &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A226722 extends PowerRankSequence {

  /** Construct the sequence. */
  public A226722() {
    super(1, -1, 0, 2, 3, 5);
  }
}
