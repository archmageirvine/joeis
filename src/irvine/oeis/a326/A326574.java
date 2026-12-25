package irvine.oeis.a326;

import irvine.oeis.base.EqualSumAntichains;

/**
 * A326574 Number of antichains of subsets of {1..n} with equal edge-sums.
 * @author Gregory Morse
 */
public class A326574 extends EqualSumAntichains {

  /** Construct the sequence. */
  public A326574() {
    super(false, true);
  }
}
