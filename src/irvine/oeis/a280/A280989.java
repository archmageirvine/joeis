package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A280989 Rounded percent probability that a positive test result for some condition is a true positive when n% of the tested population has that condition and the test is 95% accurate.
 * @author Georg Fischer, Gregory Morse
 */
public class A280989 extends FiniteSequence {

  /** Construct the sequence. */
  public A280989() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 100; ++n) {
      final int d = 9 * n + 50;
      add(Z.valueOf((950 * n + d / 2) / d));
    }
  }
}
