package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005188;

/**
 * A114904 Sorted numbers of digits of any base-10 narcissistic number.
 * @author Georg Fischer
 */
public class A114904 extends FiniteSequence {

  /** Construct the sequence. */
  public A114904() {
    super(1, FINITE, new Z[0]);
    int length = 0;
    for (final Z n : new A005188().getInitTerms()) {
      final int digits = Functions.DIGIT_LENGTH.i(n);
      if (digits > length) {
        add(Z.valueOf(digits));
        length = digits;
      }
    }
  }
}
