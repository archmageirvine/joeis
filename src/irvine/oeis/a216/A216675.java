package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004003;

/**
 * A216675 Number of ways one can draw arrows between adjacent nodes of an n X n grid such that each node has one outgoing and one incoming arrow.
 * @author Georg Fischer
 */
public class A216675 extends Sequence1 {

  private final A004003 mTilings = new A004003();
  private int mN = 0;

  @Override
  public Z next() {
    return (++mN & 1) == 1 ? Z.ZERO : mTilings.a(mN / 2).square();
  }
}
