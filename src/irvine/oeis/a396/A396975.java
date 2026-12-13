package irvine.oeis.a396;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence1;

/**
 * A396975 Follow along the squares in the Hilbert curve. Place a chess king at each square that is not attacked by an existing king. This sequence gives the squares occupied by the kings.
 * @author Gregory Morse
 */
public class A396975 extends Sequence1 {

  private final HilbertChess mChess = new HilbertChess(Lattices.Z2Q, false);

  @Override
  public Z next() {
    return Z.valueOf(mChess.play());
  }
}
