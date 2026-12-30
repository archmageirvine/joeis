package irvine.oeis.a065;

import java.util.ArrayList;
import java.util.List;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A065401 Number of normal play partisan games born on or before day n.
 * @author Gregory Morse
 */
public class A065401 extends Sequence0 {

  private List<Z> mGames = new ArrayList<>();

  private static boolean comparable(final Z options, final Z game) {
    for (Z s = options; !s.isZero();) {
      final int bit = s.getLowestSetBit();
      final Z other = Z.valueOf(bit / 2);
      if (ShortGame.atLeast(game, other) || ShortGame.atLeast(other, game)) {
        return true;
      }
      s = s.clearBit(bit);
    }
    return false;
  }

  @Override
  public Z next() {
    // Neither side of a canonical game contains dominated options.
    final List<Z> sets = new ArrayList<>();
    sets.add(Z.ZERO);
    for (final Z game : mGames) {
      final int bit = Math.multiplyExact(2, game.intValueExact());
      for (int k = sets.size() - 1; k >= 0; --k) {
        final Z set = sets.get(k);
        if (!comparable(set, game)) {
          sets.add(set.setBit(bit));
        }
      }
    }
    mGames = new ArrayList<>();
    for (final Z right : sets) {
      final Z odd = right.multiply2();
      for (final Z left : sets) {
        final Z game = left.or(odd);
        if (ShortGame.canonical(game).equals(game)) {
          mGames.add(game);
        }
      }
    }
    return Z.valueOf(mGames.size());
  }
}
