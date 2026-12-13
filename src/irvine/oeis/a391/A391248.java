package irvine.oeis.a391;

import irvine.oeis.CarrylessDivisorProductSequence;

/**
 * A391248 Odd composites k such that for all divisor pairs (d, k/d), d &lt;= k/d, it holds that k = A048720(k/d, A065621(d)).
 * @author Gregory Morse
 */
public class A391248 extends CarrylessDivisorProductSequence {

  /** Construct the sequence. */
  public A391248() {
    super(2);
  }
}
