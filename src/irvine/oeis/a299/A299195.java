package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A299195 Number of ordered ways of writing n^4 as a sum of n fourth powers of positive integers.
 * @author Gregory Morse
 */
public class A299195 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A299195() {
    super(0, 4, 1, false, n -> n, n -> Z.valueOf(n).pow(4).longValueExact());
  }
}
