package irvine.oeis.a218;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A218560 Numbers with d distinct ternary digits (d=1,2,3) such that for each k=1,...,d, some digit occurs exactly k times.
 * @author Georg Fischer, Gregory Morse
 */
public class A218560 extends FiniteSequence {

  /** Construct the sequence. */
  public A218560() {
    super(1, FINITE, new Z[0]);
    // At most 1 + 2 + 3 ternary digits.
    for (int k = 0; k < 729; ++k) {
      final int[] counts = new int[3];
      int t = k;
      do {
        ++counts[t % 3];
        t /= 3;
      } while (t != 0);
      Arrays.sort(counts);
      if (counts[0] == 0 && counts[1] == 0 && counts[2] == 1
        || counts[0] == 0 && counts[1] == 1 && counts[2] == 2
        || counts[0] == 1 && counts[1] == 2 && counts[2] == 3) {
        add(Z.valueOf(k));
      }
    }
  }
}
