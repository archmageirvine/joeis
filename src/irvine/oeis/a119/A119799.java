package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A119799 Numbers m such that m, m+1 and 2*m have the same number of distinct digits in decimal representation.
 * @author Gregory Morse
 */
public class A119799 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A119799() {
    super(1, 0, n -> {
      final int k = Functions.DISTINCT_DIGIT_COUNT.i(10, n);
      return Functions.DISTINCT_DIGIT_COUNT.i(10, n + 1) == k && Functions.DISTINCT_DIGIT_COUNT.i(10, Z.valueOf(n).multiply2()) == k;
    });
  }
}
