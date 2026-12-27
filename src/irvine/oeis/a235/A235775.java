package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A235775 a(n) = A047842(A047842(n)), say what you see, once repeated.
 * @author Gregory Morse
 */
public class A235775 extends LambdaSequence {

  private static Z describe(final Z n) {
    final int[] digits = ZUtils.digitCounts(n);
    final StringBuilder s = new StringBuilder();
    for (int k = 0; k < digits.length; ++k) {
      if (digits[k] != 0) {
        s.append(digits[k]).append(k);
      }
    }
    return new Z(s);
  }

  /** Construct the sequence. */
  public A235775() {
    super(0, n -> describe(describe(Z.valueOf(n))));
  }
}
