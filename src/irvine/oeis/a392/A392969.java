package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A392969 Positive integers whose multiset of digits cannot be reduced to {0} by repeatedly replacing two digits with the digits of their sum, absolute difference, or product.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A392969 extends FiniteSequence {

  /** Construct the sequence. */
  public A392969() {
    super(1, FINITE, new int[0]);
    // Any triple reduces to zero, which can absorb all remaining digits.
    final boolean[] reducible = new boolean[100];
    reducible[0] = true;
    for (int k = 1; k < reducible.length; ++k) {
      final int a = k / 10;
      final int b = k % 10;
      reducible[k] = a != 0 && (reducible[a + b] || reducible[Math.abs(a - b)] || reducible[a * b]);
      if (!reducible[k]) {
        add(Z.valueOf(k));
      }
    }
  }
}
