package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence.Mode;
import junit.framework.TestCase;

/**
 * Tests for insertion fractalizations and inverse positions.
 * @author Gregory Morse
 */
public class InsertionFractalSequenceTest extends TestCase {

  public void testMiddleInsertion() {
    final Sequence f = new InsertionFractalSequence(new LambdaSequence(1, n -> Z.valueOf(1 + n / 2)), Mode.FRACTAL);
    final Sequence p = new InsertionFractalSequence(new LambdaSequence(1, n -> Z.valueOf(1 + n / 2)), Mode.ARRAY);
    final Sequence q = new InsertionFractalSequence(new LambdaSequence(1, n -> Z.valueOf(1 + n / 2)), Mode.INVERSE);
    int start = 0;
    for (int n = 1; n <= 35; ++n) {
      final int[] row = new int[n];
      for (int symbol = 1; symbol <= n; ++symbol) {
        // Compute each symbol's position independently of the other symbols.
        int pos = 1 + symbol / 2;
        for (int inserted = symbol + 1; inserted <= n; ++inserted) {
          if (1 + inserted / 2 <= pos) {
            ++pos;
          }
        }
        row[pos - 1] = symbol;
        assertEquals(Z.valueOf(start + pos), p.next());
      }
      for (final int value : row) {
        assertEquals(Z.valueOf(value), f.next());
        assertEquals(Z.valueOf(start + value), q.next());
      }
      start += n;
    }
  }
}
