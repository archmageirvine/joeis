package irvine.oeis.a266;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A266916 Multiply and add: distinct numbers a*b + c*d + e*f + g*h + i*j where a..j are permutations of 0..9.
 * @author Georg Fischer, Gregory Morse
 */
public class A266916 extends FiniteSequence {

  private static void search(final TreeSet<Integer> values, final int mask, final int sum) {
    if (mask == 0) {
      values.add(sum);
      return;
    }
    final int i = Integer.numberOfTrailingZeros(mask);
    final int rest = mask & (mask - 1);
    for (int m = rest; m != 0; m &= m - 1) {
      final int j = Integer.numberOfTrailingZeros(m);
      search(values, rest ^ (1 << j), sum + i * j);
    }
  }

  /** Construct the sequence. */
  public A266916() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    search(values, 1023, 0);
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
