package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a214.A214772;

/**
 * A065003 Not McNugget numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A065003 extends FiniteSequence {

  /** Construct the sequence. */
  public A065003() {
    super(1, FINITE, new Z[0]);
    // Six consecutive representable totals cover all subsequent totals by adding sixes.
    final A214772 counts = new A214772();
    int run = 0;
    for (int k = 0; run < 6; ++k) {
      if (counts.next().isZero()) {
        add(Z.valueOf(k));
        run = 0;
      } else {
        ++run;
      }
    }
  }
}
