package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitSetMinimum;

/**
 * A178341 Smallest multiple of 3 such that decimals digits 1, ..., k (k = 1, ..., 9) and 0 appear in any order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178341 extends FiniteSequence {

  /** Construct the sequence. */
  public A178341() {
    super(1, FINITE, new Z[0]);
    int mask = 0;
    for (int k = 1; k <= 10; ++k) {
      mask |= 1 << (k % 10);
      add(Z.valueOf(DigitSetMinimum.least(mask, false, n -> n % 3 == 0)));
    }
  }
}
