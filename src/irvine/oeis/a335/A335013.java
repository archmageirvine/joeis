package irvine.oeis.a335;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A335013 Middle side lengths of equable Heronian triangles.
 * @author Georg Fischer, Gregory Morse
 */
public class A335013 extends FiniteSequence {

  A335013(final int side) {
    super(1, FINITE, new Z[0]);
    // For sides y+z, x+z, x+y, Heron gives xyz = 4(x+y+z).
    // Since x >= y >= z, we have 4 < yz <= 12.
    final List<Z> lengths = new ArrayList<>();
    for (int z = 1; z * z <= 12; ++z) {
      for (int y = z; y * z <= 12; ++y) {
        final int d = y * z - 4;
        if (d > 0 && 4 * (y + z) % d == 0) {
          final int x = 4 * (y + z) / d;
          if (x >= y) {
            lengths.add(Z.valueOf(side == 0 ? y + z : side == 1 ? x + z : x + y));
          }
        }
      }
    }
    Collections.sort(lengths);
    lengths.forEach(this::add);
  }

  /** Construct the sequence. */
  public A335013() {
    this(1);
  }
}
