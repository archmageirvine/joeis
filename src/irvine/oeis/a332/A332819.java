package irvine.oeis.a332;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A332819 a(n) = A108548(A064989(A332808(n))).
 * @author Gregory Morse
 */
public class A332819 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A332819() {
    super(new PrimeShiftFactors(true), -1, (f, g) -> g.product());
  }
}
