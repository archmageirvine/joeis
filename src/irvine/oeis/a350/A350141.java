package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A350141 Times when clock hands are most nearly equidistant - expressed exactly as a(n)*43200/1427 seconds after 00:00:00.
 * @author Georg Fischer, Gregory Morse
 */
public class A350141 extends FiniteSequence {

  /** Construct the sequence. */
  public A350141() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 22; ++n) {
      final int k = n + (n - 1) / 2;
      final int m = k * 1427 / 33;
      add(Z.valueOf(m + ((m - k) & 1)));
    }
  }
}
