package irvine.oeis.a356;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitSetRows;
import java.util.Arrays;

/**
 * A356981 Numbers k such that the sum of distinct digits of k equals the sum of the prime divisors of k.
 * @author Gregory Morse
 */
public class A356981 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A356981() {
    super(1, n -> DigitSetRows.digitSum(DigitSetRows.mask(Z.valueOf(n))) == Arrays.stream(Jaguar.factor(n).toZArray()).mapToLong(Z::longValueExact).sum());
  }
}
