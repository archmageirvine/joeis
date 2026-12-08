package irvine.oeis.a106;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A106486 Number of edges in combinatorial game trees.
 * @author Gregory Morse
 */
public class A106486 extends Sequence0 implements DirectSequence {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z a(final Z n) {
    return ShortGame.edges(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
