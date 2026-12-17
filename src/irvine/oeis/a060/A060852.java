package irvine.oeis.a060;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A060852 Sum of number of pips on dice in shape of Platonic solids.
 * @author Georg Fischer, Gregory Morse
 */
public class A060852 extends FiniteSequence {

  /** Construct the sequence. */
  public A060852() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> faces = new TreeSet<>();
    // Euler's formula for p-gonal faces with q faces at each vertex.
    for (int p = 3; p <= 5; ++p) {
      for (int q = 3; (p - 2) * (q - 2) < 4; ++q) {
        faces.add(4 * q / (2 * p + 2 * q - p * q));
      }
    }
    for (final int n : faces) {
      add(Z.valueOf(n * (n + 1) / 2));
    }
  }
}
