package irvine.oeis.a027;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A027887 Possible hands in the card game Skat.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A027887 extends FiniteSequence {

  /** Construct the sequence. */
  public A027887() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>(Arrays.asList(23, 35, 46, 59)); // Null contracts
    // Up to 11 matadors in a suit game, 4 in Grand, plus up to 7 game levels.
    for (final int base : new int[] {9, 10, 11, 12, 24}) {
      final int matadors = base == 24 ? 4 : 11;
      for (int k = 2; k <= matadors + 7; ++k) {
        values.add(base * k);
      }
    }
    values.forEach(v -> add(Z.valueOf(v)));
  }
}
