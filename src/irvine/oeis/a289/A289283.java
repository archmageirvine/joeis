package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A289283 Starting with a(1) = 1, a(n) = smallest nonnegative integer not yet in the sequence such that the last digit of a(n-1) plus the first digit of a(n) is equal to 5. The digit 0 is not allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A289283 extends FiniteSequence {

  protected A289283(final int sum) {
    super(1, FINITE, new Z[0]);
    final int[] next = new int[10];
    // For sums 5 through 9 each leading digit is exhausted before
    // any three-digit candidate is needed.
    int n = 1;
    while (true) {
      add(Z.valueOf(n));
      final int first = sum - n % 10;
      if (first <= 0) {
        return;
      }
      int k = next[first];
      if (k == 0) {
        k = first == 1 ? 11 : first;
      }
      if (k >= 10 && k % 10 == 0) {
        throw new IllegalStateException();
      }
      n = k;
      next[first] = k < 10 ? 10 * k + 1 : k + 1;
    }
  }

  /** Construct the sequence. */
  public A289283() {
    this(5);
  }
}
