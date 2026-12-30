package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.GreedyLineMex;
import irvine.oeis.Sequence0;

/**
 * A274650 Triangle read by rows: T(n,k), (0 &lt;= k &lt;= n), in which each term is the least nonnegative integer such that no row, column, diagonal, or antidiagonal contains a repeated term.
 * @author Gregory Morse
 */
public class A274650 extends Sequence0 {

  private final GreedyLineMex mBoard = new GreedyLineMex(true);
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return Z.valueOf(mBoard.fill(mK, mN));
  }
}
