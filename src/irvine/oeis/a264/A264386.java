package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A264386 Gergonne's 27-card trick with three piles: finding a card after three dealings with pile information.
 * @author Georg Fischer, Gregory Morse
 */
public class A264386 extends FiniteSequence {

  /** Construct the sequence. */
  public A264386() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n < 27; ++n) {
      add(Z.valueOf(1 + n / 9 + 3 * (n / 3 % 3) + 9 * (n % 3)));
    }
  }
}
