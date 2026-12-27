package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A104340 Numbers n such that (digital reversal of n) - n = 9.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104340 extends FiniteSequence {

  protected A104340(final int difference) {
    super(1, FINITE, new Z[0]);
    // Equal outer digits give a multiple of 10. For unequal outer digits
    // and at least three places, the absolute difference is at least 99.
    for (int n = 10; n < 100; ++n) {
      if (Functions.REVERSE.i(n) - n == difference) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A104340() {
    this(9);
  }
}
