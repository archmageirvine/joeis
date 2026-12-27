package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A361339 a(n) is the smallest k such that A361338(k) = n.
 * @author Georg Fischer, Gregory Morse
 */
public class A361339 extends FiniteSequence {

  /** Construct the sequence. */
  public A361339() {
    super(1, FINITE, new Z[0]);
    final A361338 counts = new A361338();
    counts.next();
    final int[] first = new int[11];
    int missing = 10;
    for (int k = 1; missing != 0; ++k) {
      final int n = counts.next().intValue();
      if (first[n] == 0) {
        first[n] = k;
        --missing;
      }
    }
    for (int n = 1; n <= 10; ++n) {
      add(Z.valueOf(first[n]));
    }
  }
}
