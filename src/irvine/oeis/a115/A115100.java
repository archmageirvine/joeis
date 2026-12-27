package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A115100 Mayan calendar periods in days.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115100 extends FiniteSequence {

  /** Construct the sequence. */
  public A115100() {
    super(1, FINITE, new Z[0]);
    // Long Count radices from the k'in through the cycle of 13 b'ak'tuns.
    Z days = Z.ONE;
    add(days);
    for (final int radix : new int[] {20, 18, 20, 20, 13}) {
      days = days.multiply(radix);
      add(days);
    }
  }
}
