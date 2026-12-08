package irvine.oeis.a126;

import irvine.math.MemoryFunctionInt2;
import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A126000 Table giving A106486-codes for each equivalence class of combinatorial games.
 * @author Gregory Morse
 */
public class A126000 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A126000() {
    super(1, new MemoryFunctionInt2<Z>() {
      private final MemorySequence mGames = MemorySequence.cache(0, new A126011());

      @Override
      protected Z compute(final int n, final int k) {
        final Z game = mGames.a(n - 1);
        if (k == 1) {
          return game;
        }
        Z code = get(n, k - 1);
        do {
          code = code.add(1);
        } while (!ShortGame.equivalent(code, game));
        return code;
      }
    });
  }
}
