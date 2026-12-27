package irvine.oeis.a263;

import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A263383 Lengths of cycles of permutation A263327.
 * @author Georg Fischer, Gregory Morse
 */
public class A263383 extends FiniteSequence {

  /** Construct the sequence. */
  public A263383() {
    super(1, FINITE, new Z[0]);
    final int[] p = A263329.permutation();
    final boolean[] seen = new boolean[p.length];
    final TreeMap<Integer, Z> lengths = new TreeMap<>();
    for (int k = 0; k < p.length; ++k) {
      if (!seen[k]) {
        int max = k;
        int length = 0;
        for (int j = k; !seen[j]; j = p[j]) {
          seen[j] = true;
          max = Math.max(max, j);
          ++length;
        }
        lengths.put(max, Z.valueOf(length));
      }
    }
    lengths.values().forEach(this::add);
  }
}
