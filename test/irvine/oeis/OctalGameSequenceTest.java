package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;
import junit.framework.TestCase;

/**
 * Tests for octal heap games and the digit gap composition.
 * @author Gregory Morse
 */
public class OctalGameSequenceTest extends TestCase {

  private static void checkGame(final String code, final int... digits) {
    final Sequence game = new OctalGameSequence(code);
    final int[] grundy = new int[40];
    for (int n = 1; n < grundy.length; ++n) {
      final Set<Integer> options = new HashSet<>();
      for (int a = 0; a <= n; ++a) {
        for (int b = 0; b <= n - a; ++b) {
          final int removed = n - a - b;
          final int heaps = (a == 0 ? 0 : 1) + (b == 0 ? 0 : 1);
          if (removed < digits.length && (digits[removed] & (1 << heaps)) != 0) {
            options.add(grundy[a] ^ grundy[b]);
          }
        }
      }
      while (options.contains(grundy[n])) {
        ++grundy[n];
      }
      assertEquals(code + " at " + n, Z.valueOf(grundy[n]), game.next());
    }
  }

  public void testLegalMoves() {
    checkGame("0.314", 0, 3, 1, 4);
    checkGame("0.7007", 0, 7, 0, 0, 7);
    checkGame("4.327", 4, 3, 2, 7);
    checkGame("4.0", 4, 0);
  }

  public void testDigitGaps() {
    final Sequence gaps = new SimpleTransformSequence(1, new DifferenceSequence(1, new FilterPositionSequence(1, new A000796(), 1)), k -> k.subtract(1));
    assertEquals(Z.ONE, gaps.next());
    assertEquals(Z.valueOf(33), gaps.next());
    assertEquals(Z.TWO, gaps.next());
  }
}
