package irvine.oeis.a246;

import java.util.ArrayDeque;
import java.util.Arrays;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A246924 8 X 8 square array read by rows: T(i,j) = number of moves of a knight to reach the square (i,j) when starting from the square (1,2).
 * @author Georg Fischer, Gregory Morse
 */
public class A246924 extends FiniteSequence {

  A246924(final int start) {
    super(1, FINITE, new Z[0]);
    final int[] distance = new int[64];
    Arrays.fill(distance, -1);
    distance[start] = 0;
    final ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.add(start);
    while (!queue.isEmpty()) {
      final int square = queue.remove();
      for (final long point : Lattices.KNIGHT.neighbours(Lattices.KNIGHT.toPoint(square % 8, square / 8))) {
        final int x = (int) Lattices.KNIGHT.ordinate(point, 0);
        final int y = (int) Lattices.KNIGHT.ordinate(point, 1);
        if (x >= 0 && x < 8 && y >= 0 && y < 8 && distance[8 * y + x] == -1) {
          distance[8 * y + x] = distance[square] + 1;
          queue.add(8 * y + x);
        }
      }
    }
    for (final int d : distance) {
      add(Z.valueOf(d));
    }
  }

  /** Construct the sequence. */
  public A246924() {
    this(1);
  }
}
