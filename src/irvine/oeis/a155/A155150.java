package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A155150 Numbers k such that k^4 has exactly 4 distinct decimal digits.
 * @author Gregory Morse
 */
public class A155150 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A155150() {
    super(1, 1, k -> Functions.DISTINCT_DIGIT_COUNT.i(Z.valueOf(k).pow(4)) == 4);
  }
}
