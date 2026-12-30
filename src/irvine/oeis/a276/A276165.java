package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A276165 a(n) is the first-player score difference of a "Coins in a Row" game over the n-th row of A066099 using a minimax strategy.
 * @author Gregory Morse
 */
public class A276165 extends CompositionPartSequence {

  protected A276165(final int player) {
    super(0, 0, parts -> {
      final long[] score = new long[parts.length + 1];
      long sum = 0;
      // Best score difference on [left, right], updating shorter intervals in place.
      for (int right = 0; right < parts.length; ++right) {
        sum += parts[right];
        for (int left = right; left >= 0; --left) {
          score[left] = Math.max(parts[left] - score[left + 1], parts[right] - score[left]);
        }
      }
      return Z.valueOf(player == 0 ? score[0] : (sum + (player == 1 ? score[0] : -score[0])) / 2);
    });
  }

  /** Construct the sequence. */
  public A276165() {
    this(0);
  }
}
