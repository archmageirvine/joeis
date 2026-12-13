package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.GreedyLineMex;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;

/**
 * A275103 Hilbert curve constructed by greedy algorithm, such that each element is the smallest positive integer possible and that all rows, columns, and diagonals contain distinct numbers.
 * @author Gregory Morse
 */
public class A275103 extends Sequence0 {

  private final GreedyLineMex mMex = new GreedyLineMex(true);
  private final Sequence mX = new A059252();
  private final Sequence mY = new A059253();

  @Override
  public Z next() {
    return Z.valueOf(mMex.fill(mX.next().longValueExact(), mY.next().longValueExact()) + 1L);
  }
}
