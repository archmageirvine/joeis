package irvine.oeis.a396;

import irvine.math.HexSpiral;
import irvine.math.z.Z;
import irvine.oeis.GlinskiQueenSpiral;
import irvine.oeis.Sequence1;

/**
 * A396292 In Glinski's hexagonal chess, these are the cells in the hexagonal spiral that can be reached by a Glinski queen placed at cell 0.
 * @author Gregory Morse
 */
public class A396292 extends Sequence1 {

  private final HexSpiral mSpiral = new HexSpiral();
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      for (final int line : GlinskiQueenSpiral.lines(mSpiral.next())) {
        if (line == 0) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
