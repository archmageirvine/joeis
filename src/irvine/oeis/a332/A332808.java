package irvine.oeis.a332;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.transform.PrimeShiftPermutation;

/**
 * A332808 Fully multiplicative with a(p) = A332806(A000720(p)).
 * @author Gregory Morse
 */
public class A332808 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A332808() {
    super(new PrimeShiftFactors(true), true);
  }
}
