package irvine.oeis.a126;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A126011 A106486-encodings for the minimal representatives of each equivalence class of the finite combinatorial games.
 * @author Gregory Morse
 */
public class A126011 extends Sequence0 {

  private final List<Z> mKnown = new ArrayList<>();
  private final BitSet mOptions = new BitSet();

  private Z candidate() {
    // A canonical game's options are canonical, with smaller codes.
    // Count in binary over those bit positions only.
    final int next = mOptions.nextClearBit(0);
    mOptions.clear(0, next);
    mOptions.set(next);
    Z code = Z.ZERO;
    for (int j = mOptions.nextSetBit(0); j >= 0; j = mOptions.nextSetBit(j + 1)) {
      final int bit = mKnown.get(j / 2).intValueExact();
      code = code.setBit(Math.addExact(Math.multiplyExact(2, bit), j & 1));
    }
    return code;
  }

  @Override
  public Z next() {
    Z code = Z.ZERO;
    if (!mKnown.isEmpty()) {
      do {
        code = candidate();
      } while (!ShortGame.canonical(code).equals(code));
    }
    mKnown.add(code);
    return code;
  }
}
