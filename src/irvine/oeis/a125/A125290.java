package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterNumberSequence;

/**
 * A125290 Numbers with at least two distinct digits in decimal representation, none of which is 0.
 * @author Gregory Morse
 */
public class A125290 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A125290() {
    super(1, n -> ZUtils.digitCounts(n)[0] == 0 && Functions.DISTINCT_DIGIT_COUNT.i(10, n) > 1);
  }
}
