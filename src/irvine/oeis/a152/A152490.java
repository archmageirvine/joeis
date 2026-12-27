package irvine.oeis.a152;

import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A152490 Determinants of first 4x4 part of A051731 whose columns has been shifted with sequence A152489.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A152490 extends FiniteSequence {

  /** Construct the sequence. */
  public A152490() {
    super(1, FINITE, new Z[0]);
    final A152489 shifts = new A152489();
    final MatrixRing<Z> ring = new MatrixRing<>(4, Integers.SINGLETON);
    final DefaultMatrix<Z> m = new DefaultMatrix<>(4, 4, Z.ZERO);
    for (int k = 0; k < shifts.size(); k += 4) {
      for (int j = 1; j <= 4; ++j) {
        final int offset = shifts.a(k + j).intValueExact();
        for (int i = 1; i <= 4; ++i) {
          m.set(i - 1, j - 1, (i + offset) % j == 0 ? Z.ONE : Z.ZERO);
        }
      }
      add(ring.det(m));
    }
  }
}
