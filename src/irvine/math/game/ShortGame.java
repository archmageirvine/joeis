package irvine.math.game;

import irvine.math.z.Z;

/**
 * Normal-play partizan games encoded with even bits for left options and odd bits for right options.
 * The option at bit b has code floor(b/2).
 * @author Gregory Morse
 */
public final class ShortGame {

  private ShortGame() {
  }

  /**
   * Count edges in the game tree.
   * @param game game code
   * @return edge count
   */
  public static Z edges(final Z game) {
    Z total = Z.ZERO;
    for (Z options = game; !options.isZero();) {
      final int k = options.getLowestSetBit();
      total = total.add(edges(Z.valueOf(k / 2))).add(1);
      options = options.clearBit(k);
    }
    return total;
  }

  /**
   * Test the normal-play comparison g &gt;= h.
   * @param g first game
   * @param h second game
   * @return whether g is at least h
   */
  public static boolean atLeast(final Z g, final Z h) {
    if (g.equals(h)) {
      return true;
    }
    for (Z options = g; !options.isZero();) {
      final int k = options.getLowestSetBit();
      if ((k & 1) != 0 && atLeast(h, Z.valueOf(k / 2))) {
        return false;
      }
      options = options.clearBit(k);
    }
    for (Z options = h; !options.isZero();) {
      final int k = options.getLowestSetBit();
      if ((k & 1) == 0 && atLeast(Z.valueOf(k / 2), g)) {
        return false;
      }
      options = options.clearBit(k);
    }
    return true;
  }

  /**
   * Test equality in the normal-play game order.
   * @param g first game
   * @param h second game
   * @return whether the games are equivalent
   */
  public static boolean equivalent(final Z g, final Z h) {
    return atLeast(g, h) && atLeast(h, g);
  }

  /**
   * Negate the game by exchanging left and right recursively.
   * @param game game code
   * @return negative game code
   */
  public static Z negate(final Z game) {
    Z result = Z.ZERO;
    for (Z options = game; !options.isZero();) {
      final int k = options.getLowestSetBit();
      final int j = negate(Z.valueOf(k / 2)).intValueExact();
      result = result.setBit(Math.addExact(Math.multiplyExact(2, j), (k ^ 1) & 1));
      options = options.clearBit(k);
    }
    return result;
  }

  private static boolean dominates(final Z game, final int k, final Z option) {
    for (Z others = game.clearBit(k); !others.isZero();) {
      final int j = others.getLowestSetBit();
      if (((k ^ j) & 1) == 0) {
        final Z other = Z.valueOf(j / 2);
        if ((k & 1) == 0 ? atLeast(other, option) : atLeast(option, other)) {
          return true;
        }
      }
      others = others.clearBit(j);
    }
    return false;
  }

  private static Z bypass(final Z game, final int k, final Z option) {
    for (Z replies = option; !replies.isZero();) {
      final int j = replies.getLowestSetBit();
      if (((k ^ j) & 1) != 0) {
        final Z reply = Z.valueOf(j / 2);
        if ((k & 1) == 0 ? atLeast(game, reply) : atLeast(reply, game)) {
          Z result = game.clearBit(k);
          for (Z continuations = reply; !continuations.isZero();) {
            final int i = continuations.getLowestSetBit();
            if (((k ^ i) & 1) == 0) {
              result = result.setBit(i);
            }
            continuations = continuations.clearBit(i);
          }
          return result;
        }
      }
      replies = replies.clearBit(j);
    }
    return game;
  }

  private static Z reduce(final Z game) {
    for (Z options = game; !options.isZero();) {
      final int k = options.getLowestSetBit();
      final Z option = Z.valueOf(k / 2);
      if (dominates(game, k, option)) {
        return game.clearBit(k);
      }
      final Z reversed = bypass(game, k, option);
      if (!reversed.equals(game)) {
        return reversed;
      }
      options = options.clearBit(k);
    }
    return game;
  }

  /**
   * Return the unique canonical form, which has the least code in its equivalence class.
   * @param game game code
   * @return canonical game code
   */
  public static Z canonical(final Z game) {
    Z normalized = Z.ZERO;
    for (Z options = game; !options.isZero();) {
      final int k = options.getLowestSetBit();
      normalized = normalized.setBit(2 * canonical(Z.valueOf(k / 2)).intValueExact() + (k & 1));
      options = options.clearBit(k);
    }
    while (true) {
      // Each change deletes a bit or replaces it with smaller bits.
      final Z reduced = reduce(normalized);
      if (reduced.equals(normalized)) {
        return reduced;
      }
      normalized = reduced;
    }
  }
}
