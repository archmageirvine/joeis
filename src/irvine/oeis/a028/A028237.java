package irvine.oeis.a028;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A028237 Numbers that are not the sum of 2 or more distinct positive squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A028237 extends FiniteSequence {

  /** Construct the sequence. */
  public A028237() {
    super(1, FINITE, new Z[0]);
    final BitSet reachable = new BitSet();
    final BitSet sums = new BitSet();
    for (int k = 1; ; ++k) {
      final int square = k * k;
      for (int n = reachable.length() - 1; n >= 1; --n) {
        if (reachable.get(n)) {
          sums.set(n + square);
          reachable.set(n + square);
        }
      }
      reachable.set(square);
      // A run as long as the next square extends indefinitely:
      // adding that square joins the run to its translate, increasing
      // its length by more than the next difference of squares.
      final int next = (k + 1) * (k + 1);
      final int start = sums.previousClearBit(next + next - 1) + 1;
      if (start <= next) {
        for (int n = sums.nextClearBit(1); n < start; n = sums.nextClearBit(n + 1)) {
          add(Z.valueOf(n));
        }
        break;
      }
    }
  }
}
