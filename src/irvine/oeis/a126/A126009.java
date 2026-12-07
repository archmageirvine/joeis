package irvine.oeis.a126;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.memory.MemorySequence;

/**
 * A126009 Permutation of canonical game indices induced by game negation.
 * @author Gregory Morse
 */
public class A126009 extends Sequence0 {

  private final MemorySequence mGames = MemorySequence.cache(0, new A126011());
  private long mN = -1;

  @Override
  public Z next() {
    final Z negative = ShortGame.negate(mGames.a(++mN));
    // Negation preserves canonical form and hence the minimum code.
    long k = 0;
    while (mGames.a(k).compareTo(negative) < 0) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
