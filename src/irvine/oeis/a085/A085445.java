package irvine.oeis.a085;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A085445 Numbers equal to exactly twice the sum of the products of each of their digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085445 extends FiniteSequence {

  /** Construct the sequence. */
  public A085445() {
    super(1, FINITE, new Z[0]);
    // For k digits, 2 * (9k)^2 is too small as soon as k >= 5.
    for (int s = 0; s <= 4 * 9; ++s) {
      final int n = 2 * s * s;
      if (Functions.DIGIT_SUM.i(n) == s) {
        add(Z.valueOf(n));
      }
    }
  }
}
