package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.ca.ToroidalLife;

/**
 * A385414 Number of distinct states of Conway's Game of Life, starting from an n-th level Hilbert curve on a toroidal 2^(n+1)-1 by 2^(n+1)-1 grid.
 * @author Gregory Morse
 */
public class A385414 extends LambdaSequence {

  /** Construct the sequence. */
  public A385414() {
    super(0, n -> Z.valueOf(count(Math.toIntExact(n))));
  }

  private static long count(final int n) {
    final int scale = Z.ONE.shiftLeft(n).intValueExact();
    final ToroidalLife game = new ToroidalLife(Math.addExact(scale, scale - 1));
    final Sequence xs = new A059252();
    final Sequence ys = new A059253();
    int previousX = 0;
    int previousY = 0;
    // A full level uses scale squared vertices; the intervening midpoints are live too.
    for (long k = 0; k < (long) scale * scale; ++k) {
      final int x = xs.next().intValueExact();
      final int y = ys.next().intValueExact();
      game.setAlive(2 * x, 2 * y);
      if (k > 0) {
        game.setAlive(x + previousX, y + previousY);
      }
      previousX = x;
      previousY = y;
    }
    return game.countDistinct();
  }
}
