package irvine.oeis.a294;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A294510 Residues modulo 24 of curvatures in the Apollonian circle packing A042944.
 * @author Georg Fischer, Gregory Morse
 */
public class A294510 extends FiniteSequence {

  /** Construct the sequence. */
  public A294510() {
    super(1, FINITE, new Z[0]);
    final TreeSet<int[]> seen = new TreeSet<>(Arrays::compare);
    final TreeSet<Integer> values = new TreeSet<>();
    final ArrayDeque<int[]> queue = new ArrayDeque<>();
    queue.add(new int[]{2, 3, 6, 23});
    while (!queue.isEmpty()) {
      final int[] a = queue.remove();
      if (seen.add(a)) {
        final int sum = a[0] + a[1] + a[2] + a[3];
        for (int k = 0; k < 4; ++k) {
          values.add(a[k]);
          final int[] b = a.clone();
          b[k] = Math.floorMod(2 * sum - 3 * a[k], 24);
          Arrays.sort(b);
          queue.add(b);
        }
      }
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
