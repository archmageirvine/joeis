package irvine.oeis.a321;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321153 Possible total numbers of pips when rolling two dice in backgammon.
 * @author Georg Fischer, Gregory Morse
 */
public class A321153 extends FiniteSequence {

  /** Construct the sequence. */
  public A321153() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> sums = new TreeSet<>();
    for (int i = 1; i <= 6; ++i) {
      for (int j = i; j <= 6; ++j) {
        sums.add(i == j ? 4 * i : i + j);
      }
    }
    for (final int n : sums) {
      add(Z.valueOf(n));
    }
  }
}
