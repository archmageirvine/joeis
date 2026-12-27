package irvine.oeis.a221;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A221669 3 x 3 magic square containing seven squares, read by rows.
 * @author Georg Fischer, Gregory Morse
 */
public class A221669 extends FiniteSequence {

  /** Construct the sequence. */
  public A221669() {
    super(1, FINITE, new Z[0]);
    // Opposite entries sum to twice the center e. Search for square
    // pairs e +/- b, e +/- c and two further squares in the given orientation.
    for (int root = 1; ; ++root) {
      final int e = root * root;
      final TreeSet<Integer> shifts = new TreeSet<>();
      for (int j = 1; j < root; ++j) {
        final int b = e - j * j;
        if (Z.valueOf(e + b).isSquare()) {
          shifts.add(b);
        }
      }
      for (final int b : shifts) {
        for (final int c : shifts.tailSet(b, false)) {
          final int a = c - b;
          if (a != b && e > a + c && Z.valueOf(e - a).isSquare() && Z.valueOf(e - a - c).isSquare()) {
            for (final int delta : new int[] {-a, -b, c, a + c, 0, -a - c, -c, b, a}) {
              add(Z.valueOf(e + delta));
            }
            return;
          }
        }
      }
    }
  }
}
