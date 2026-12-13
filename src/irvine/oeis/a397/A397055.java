package irvine.oeis.a397;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence0;

/**
 * A397055 Consider the Hilbert curve with its cells numbered starting at 0. Two players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of the other player; a(n) = k if the n-th cell has been occupied at the k-th turn, a(n) = 0 otherwise.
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
