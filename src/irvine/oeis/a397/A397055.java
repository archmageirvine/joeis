package irvine.oeis.a397;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence0;

/**
 * A397055
 * @author Gregory Morse
 */
public class A397055 extends Sequence0 {

  private final HilbertChess mChess = new HilbertChess(Lattices.KNIGHT, true);
  private long mN = -1;

  @Override
  public Z next() {
    return Z.valueOf(mChess.turnAt(++mN));
  }
}
