package irvine.oeis.a119;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A119461 Zero-free numbers with digit sum equal to 7.
 * @author Georg Fischer, Gregory Morse
 */
public class A119461 extends FiniteSequence {

  private static void search(final TreeSet<Z> set, final Z value, final int sum) {
    if (sum == 0) {
      set.add(value);
    } else {
      for (int d = 1; d <= Math.min(9, sum); ++d) {
        search(set, value.multiply(10).add(d), sum - d);
      }
    }
  }

  /**
   * Construct the sequence for a specified digit sum.
   * @param sum digit sum
   */
  public A119461(final int sum) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> set = new TreeSet<>();
    search(set, Z.ZERO, sum);
    for (final Z n : set) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A119461() {
    this(7);
  }
}
