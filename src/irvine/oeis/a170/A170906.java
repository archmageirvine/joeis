package irvine.oeis.a170;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A170906 Triangle read by rows: T(n,k) = number of cells that are turned from OFF to ON at stage k of the cellular automaton in the 30-60-90 triangle of hexagons defined in Comments.
 * automaton in the 30-60-90 triangle of hexagons defined in Comments.
 * @author Gregory Morse
 */
public class A170906 extends Sequence1 {

  private static final Lattice LATTICE = Lattices.HEXAGONAL;
  private MonotoneLatticeGrowth mGrowth;
  private int mN = 0;
  private int mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      final long wall = 2L * mN;
      ++mN;
      mRemaining = Math.toIntExact(wall + 1);
      mGrowth = new MonotoneLatticeGrowth(LATTICE, 1, 1, p -> {
        final long x = LATTICE.ordinate(p, 0);
        final long y = LATTICE.ordinate(p, 1);
        return 0 <= y && y <= x && x <= wall;
      }, LATTICE.origin());
    } else {
      mGrowth.advance();
    }
    --mRemaining;
    return Z.valueOf(mGrowth.size());
  }
}
