package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359651 Numbers with exactly three nonzero decimal digits and not ending with 0.
 * @author Gregory Morse
 */
public class A359651 extends FilterSequence {

  /** Construct the sequence. */
  public A359651() {
    super(1, new A000027(), k -> k.mod(10) != 0 && Functions.DIGIT_LENGTH.i(k) - ZUtils.digitCounts(k)[0] == 3);
  }
}
