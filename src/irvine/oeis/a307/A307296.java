package irvine.oeis.a307;

import java.util.BitSet;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A307296 Array read by antidiagonals:  Sprague-Grundy values for the game NimHof with 4 rules [1,0], [3,2], [1,1], [0,1].
 * @author Gregory Morse
 */
public class A307296 extends AntidiagonalSequence {

  protected A307296(final int[]... rules) {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int x, final int y) {
        final BitSet seen = new BitSet();
        for (final int[] rule : rules) {
          // The first coordinate decreases along each antidiagonal.
          for (int i = x - rule[1], j = y - rule[0]; i >= 0 && j >= 0; i -= rule[1], j -= rule[0]) {
            seen.set(get(i, j).intValueExact());
          }
        }
        return Z.valueOf(seen.nextClearBit(0));
      }
    });
  }

  /** Construct the sequence. */
  public A307296() {
    this(new int[] {1, 0}, new int[] {3, 2}, new int[] {1, 1}, new int[] {0, 1});
  }
}
