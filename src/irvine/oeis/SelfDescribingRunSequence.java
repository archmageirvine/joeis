package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;

/**
 * Extend an initial word with alternating runs whose lengths are its own symbols.
 * @author Gregory Morse
 */
public class SelfDescribingRunSequence extends Sequence1 {
  private final Queue<Integer> mPending = new ArrayDeque<>();
  private int mSymbol;

  /**
   * Construct the sequence.
   * @param seed the completed initial runs, consisting of ones and twos
   */
  protected SelfDescribingRunSequence(final int... seed) {
    for (final int symbol : seed) {
      mPending.add(symbol);
      mSymbol = symbol;
    }
  }

  @Override
  public Z next() {
    final int length = mPending.remove();
    mSymbol = 3 - mSymbol;
    for (int k = 0; k < length; ++k) {
      mPending.add(mSymbol);
    }
    return Z.valueOf(length);
  }
}
