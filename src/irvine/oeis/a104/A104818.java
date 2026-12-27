package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A104818 First occurrence of n in partition of decimal expansion of Pi A104807.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104818 extends FiniteSequence {

  /** Construct the sequence. */
  public A104818() {
    super(1, FINITE, new Z[0]);
    final A104807 seq = new A104807();
    final int[] first = new int[11];
    int missing = 10;
    for (int k = 1; missing > 0; ++k) {
      final int n = seq.next().intValueExact();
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
