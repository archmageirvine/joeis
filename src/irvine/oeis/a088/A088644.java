package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A088644 Smallest n-digit number divisible by n!.
 * @author Georg Fischer
 */
public class A088644 extends FiniteSequence {

  /** Construct the sequence. */
  public A088644() {
    super(1, FINITE, new Z[0]);
    Z factorial = Z.ONE;
    Z lower = Z.ONE;
    for (int n = 1; ; ++n) {
      factorial = factorial.multiply(n);
      final Z upper = lower.multiply(10);
      // Once n! reaches 10^n for n >= 10 it can never fall below it again.
      if (n >= 10 && factorial.compareTo(upper) >= 0) {
        break;
      }
      final Z t = lower.add(factorial).subtract(1).divide(factorial).multiply(factorial);
      if (t.compareTo(upper) < 0) {
        add(t);
      }
      lower = upper;
    }
  }
}
