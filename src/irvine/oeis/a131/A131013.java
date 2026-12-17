package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A131013 Ten-digit numbers that contain no repeated digits and are divisible by every integer from 2 through 18.
 * @author Georg Fischer, Gregory Morse
 */
public class A131013 extends FiniteSequence {

  /** Construct the sequence. */
  public A131013() {
    super(1, FINITE, new Z[0]);
    long step = 1;
    for (int k = 2; k <= 18; ++k) {
      step = Functions.LCM.l(step, k);
    }
    for (long k = step; k < 10000000000L; k += step) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(k) == 10) {
        add(Z.valueOf(k));
      }
    }
  }
}
