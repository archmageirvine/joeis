package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A125644 Table with T(n,k) = the number of Dyck paths whose ascent lengths, in order, are the k-th composition of n, for the standard composition order.
 * @author Gregory Morse
 */
public class A125644 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A125644() {
    super(0, 0, parts -> {
      Z[] counts = {Z.ONE};
      for (final int rise : parts) {
        final Z[] next = new Z[counts.length + rise - 1];
        Z sum = Z.ZERO;
        for (int h = next.length - 1; h >= 0; --h) {
          if (h >= rise - 1) {
            sum = sum.add(counts[h - rise + 1]);
          }
          next[h] = sum;
        }
        counts = next;
      }
      return counts[0];
    });
  }
}
