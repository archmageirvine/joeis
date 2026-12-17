package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005188;

/**
 * A014576 Smallest n-digit narcissistic (or Armstrong) number: smallest n-digit number equal to sum of n-th powers of its digits (or 0 if no such number exists).
 * @author Sean A. Irvine
 */
public class A014576 extends FiniteSequence {

  /** Construct the sequence. */
  public A014576() {
    super(1, FINITE, new Z[0]);
    int length = 0;
    for (final Z n : new A005188().getInitTerms()) {
      final int digits = Functions.DIGIT_LENGTH.i(n);
      if (!n.isZero() && digits > length) {
        while (++length < digits) {
          add(Z.ZERO);
        }
        add(n);
      }
    }
  }
}
