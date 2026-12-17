package irvine.oeis.a063;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A063000 Number of paths of length n+2 originating at a corner of a 4 X 4 Boggle board.
 * @author Georg Fischer, Gregory Morse
 */
public class A063000 extends FiniteSequence {

  private static void search(final long[] counts, final int pos, final int used, final int length) {
    ++counts[length];
    for (int i = 0; i < 16; ++i) {
      if ((used & (1 << i)) == 0 && Math.abs(i / 4 - pos / 4) <= 1 && Math.abs(i % 4 - pos % 4) <= 1) {
        search(counts, i, used | (1 << i), length + 1);
      }
    }
  }

  protected A063000(final int start) {
    super(0, FINITE, new Z[0]);
    final long[] counts = new long[17];
    search(counts, start, 1 << start, 1);
    for (int k = 2; k <= 16; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A063000() {
    this(0);
  }
}
