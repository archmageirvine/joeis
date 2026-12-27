package irvine.oeis.a322;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A322511 Nonnegative numbers whose digits can be formed by typing adjacent keys on a 123-456-789 keypad without repeating a digit and without changing direction.
 * @author Georg Fischer, Gregory Morse
 */
public class A322511 extends FiniteSequence {

  /** Construct the sequence. */
  public A322511() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> keys = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      keys.add(Z.valueOf(d));
      for (final int step : new int[] {-3, -1, 1, 3}) {
        int n = d;
        for (int k = d + step; k >= 1 && k <= 9 && (Math.abs(step) == 3 || (k - 1) / 3 == (d - 1) / 3); k += step) {
          n = 10 * n + k;
          keys.add(Z.valueOf(n));
        }
      }
    }
    keys.forEach(this::add);
  }
}
