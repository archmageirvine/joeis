package irvine.oeis.a396;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence1;

/**
 * A396975
 * @author Gregory Morse
 */
public class A396975 extends Sequence1 {

  private final HilbertChess mChess = new HilbertChess(Lattices.Z2Q, false);

  @Override
  public Z next() {
    return Z.valueOf(mChess.play());
  }
}
