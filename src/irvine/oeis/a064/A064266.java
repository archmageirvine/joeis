package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A064266 Lune of Jan 01 in Julian calendar for a year with Golden Number n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A064266 extends FiniteSequence {

  /** Construct the sequence. */
  public A064266() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 19; ++n) {
      add(Z.valueOf((9 + 11 * (n - 1)) % 30));
    }
  }
}
