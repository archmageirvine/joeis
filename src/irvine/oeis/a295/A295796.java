package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A295796 The only integers that cannot be partitioned into a sum of seven positive squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A295796 extends FiniteSequence {

  /** Construct the sequence. */
  public A295796() {
    super(1, FINITE, new Z[0]);
    // Four squares from {1,4,16} can cover every residue modulo 8.
    // Leave a remainder 3 mod 8, hence a sum of three odd squares.
    boolean[] sums = new boolean[4 * 16 + 3];
    sums[0] = true;
    for (int k = 0; k < 7; ++k) {
      final boolean[] next = new boolean[sums.length];
      for (int n = 0; n < sums.length; ++n) {
        if (sums[n]) {
          for (int j = 1; n + j * j < sums.length; ++j) {
            next[n + j * j] = true;
          }
        }
      }
      sums = next;
    }
    for (int n = 0; n < sums.length; ++n) {
      if (!sums[n]) {
        add(Z.valueOf(n));
      }
    }
  }
}
