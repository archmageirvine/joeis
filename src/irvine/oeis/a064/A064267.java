package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A064267 Clavis terminorum in Julian calendar for a year with Golden Number n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A064267 extends FiniteSequence {

  /** Construct the sequence. */
  public A064267() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 19; ++n) {
      // The Julian epact increases by 11 modulo 30 each year.
      final int epact = 11 * (n - 1) % 30;
      add(Z.valueOf(11 + (45 - epact) % 30));
    }
  }
}
