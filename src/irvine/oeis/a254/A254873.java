package irvine.oeis.a254;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A254873 Recam\u00e1n [divide, -, +, *]-sequence with seed 14 and step 2.
 * @author Georg Fischer, Gregory Morse
 */
public class A254873 extends FiniteSequence {

  /** Construct the sequence. */
  public A254873() {
    super(1, FINITE, new Z[0]);
    final HashSet<Integer> seen = new HashSet<>();
    int n = 14;
    while (seen.add(n)) {
      add(Z.valueOf(n));
      for (final int q : new int[] {(n & 1) == 0 ? n / 2 : 0, n - 2, n + 2, 2 * n}) {
        if (q > 0 && !seen.contains(q)) {
          n = q;
          break;
        }
      }
    }
  }
}
