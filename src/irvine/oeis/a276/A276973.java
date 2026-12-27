package irvine.oeis.a276;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A276973 Sums, in cents, of pairs of United States coins of different denominations.
 * @author Georg Fischer, Gregory Morse
 */
public class A276973 extends FiniteSequence {

  /** Construct the sequence. */
  public A276973() {
    super(1, FINITE, new Z[0]);
    final int[] coins = {1, 5, 10, 25, 50, 100};
    final TreeSet<Integer> sums = new TreeSet<>();
    for (int i = 1; i < coins.length; ++i) {
      for (int j = 0; j < i; ++j) {
        sums.add(coins[i] + coins[j]);
      }
    }
    for (final int n : sums) {
      add(Z.valueOf(n));
    }
  }
}
