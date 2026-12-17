package irvine.oeis.games;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a069.A069892;
import irvine.oeis.a069.A069893;

/**
 * Numbers on the European and American roulette wheels.
 * @author Gregory Morse
 */
public class RouletteSequence extends FiniteSequence {

  protected enum Color { ALL, RED, BLACK }

  private static Color color(final int n) {
    final boolean oddRed = n <= 10 || (n >= 19 && n <= 28);
    return ((n & 1) == 1) == oddRed ? Color.RED : Color.BLACK;
  }

  /** Construct the numbers of one color in increasing order. */
  protected RouletteSequence(final Color color) {
    super(1, FINITE, IntStream.rangeClosed(1, 36).filter(n -> color(n) == color).toArray());
  }

  /** Construct two revolutions, optionally selecting just one color. */
  protected RouletteSequence(final boolean american, final boolean clockwise, final Color color) {
    super(1, FINITE, numbers(american, clockwise, color));
  }

  private static int[] numbers(final boolean american, final boolean clockwise, final Color color) {
    final FiniteSequence wheel = american ? new A069893() : new A069892();
    final int size = american ? 38 : 37;
    // The American lists start at the other zero.
    final int start = american ? size / 2 : 0;
    return IntStream.range(0, 2 * size)
      .map(k -> wheel.a(1 + Math.floorMod(start + (clockwise ? k : -k), size)).intValueExact())
      .filter(n -> color == Color.ALL || (n != 0 && color(n) == color))
      .toArray();
  }
}
