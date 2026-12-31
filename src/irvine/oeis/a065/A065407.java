package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A065407 Number of levels in lattice formed by normal play partisan games born on day n.
 * @author Gregory Morse
 */
public class A065407 extends Sequence0 {

  private final A065401 mGames = new A065401();
  private boolean mFirst = true;

  // A game is determined by the old games below and above it.
  // A longest chain first removes the upper set in a linear extension,
  // then adds the lower set, one old game at a time.
  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return mGames.next().multiply2().add(1);
  }
}
