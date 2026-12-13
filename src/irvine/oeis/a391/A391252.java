package irvine.oeis.a391;

import irvine.oeis.CarrylessDivisorProductSequence;

/**
 * A391252 Odd composites k with more than 2 prime factors for which it holds that k = A048720(k/d, A065621(d)), for all divisor pairs (d, k/d), d &lt;= k/d.
 * @author Gregory Morse
 */
public class A391252 extends CarrylessDivisorProductSequence {

  /** Construct the sequence. */
  public A391252() {
    super(3);
  }
}
