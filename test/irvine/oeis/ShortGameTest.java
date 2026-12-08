package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.a034.A034798;
import irvine.oeis.a126.A126011;
import junit.framework.TestCase;

/**
 * Direct game-playing checks for the finite game encodings.
 * @author Gregory Morse
 */
public class ShortGameTest extends TestCase {

  private static boolean win(final int a, final int b, final boolean left) {
    // Play a-b by moving on either board and exchanging players on b.
    for (int options = a; options != 0; options &= options - 1) {
      final int k = Integer.numberOfTrailingZeros(options);
      if (((k & 1) == 0) == left && !win(k / 2, b, !left)) {
        return true;
      }
    }
    for (int options = b; options != 0; options &= options - 1) {
      final int k = Integer.numberOfTrailingZeros(options);
      if (((k & 1) != 0) == left && !win(a, k / 2, !left)) {
        return true;
      }
    }
    return false;
  }

  public void testOrderAndMinimality() {
    final A126011 representatives = new A126011();
    final List<Integer> classes = new ArrayList<>();
    for (int a = 0; a < 128; ++a) {
      Integer first = null;
      for (final int b : classes) {
        if (!win(a, b, true) && !win(a, b, false)) {
          first = b;
          break;
        }
      }
      if (first == null) {
        first = a;
        classes.add(a);
        assertEquals(Z.valueOf(a), representatives.next());
      }
      assertEquals(Z.valueOf(first), ShortGame.canonical(Z.valueOf(a)));
      assertEquals(Z.valueOf(a), ShortGame.negate(ShortGame.negate(Z.valueOf(a))));
      for (int b = 0; b < 64; ++b) {
        assertEquals(!win(a, b, false), ShortGame.atLeast(Z.valueOf(a), Z.valueOf(b)));
      }
    }
  }

  public void testPartizanIsNotImpartial() {
    // The partizan code has one Left option with code 32 (the integer -2).
    // Its corresponding impartial position has nonzero nim-value.
    final Z code = Z.ONE.shiftLeft(64);
    assertTrue(ShortGame.atLeast(Z.ZERO, code));
    // The impartial code 2^64 has only option 64, so its mex is one.
    assertTrue(new A034798().a(64).isZero());
  }
}
