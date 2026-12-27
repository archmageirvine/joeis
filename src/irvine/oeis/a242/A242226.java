package irvine.oeis.a242;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A242226 Numbers that can be written as a sum of numbers using only nonzero decimal digits in ascending order.
 * @author Georg Fischer, Gregory Morse
 */
public class A242226 extends FiniteSequence {

  static TreeSet<Z> sums(final boolean descending) {
    final TreeSet<Z> result = new TreeSet<>();
    // Each nonempty mask specifies the gaps at which to split the nine digits.
    for (int mask = 1; mask < 256; ++mask) {
      int sum = 0;
      int part = 0;
      for (int k = 0; k < 9; ++k) {
        part = 10 * part + (descending ? 9 - k : k + 1);
        if ((mask & (1 << k)) != 0) {
          sum += part;
          part = 0;
        }
      }
      result.add(Z.valueOf(sum + part));
    }
    return result;
  }

  A242226(final boolean both) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> sums = sums(false);
    if (both) {
      sums.retainAll(sums(true));
    }
    for (final Z n : sums) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A242226() {
    this(false);
  }
}
