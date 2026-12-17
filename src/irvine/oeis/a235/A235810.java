package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A235810 Numbers k such that k^3 has one or more occurrences of exactly eight different digits.
 * @author Gregory Morse
 */
public class A235810 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235810() {
    super(1, 1, k -> Functions.DISTINCT_DIGIT_COUNT.i(Z.valueOf(k).pow(3)) == 8);
  }
}
