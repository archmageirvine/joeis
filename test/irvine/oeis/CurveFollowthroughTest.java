package irvine.oeis;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.a163.A163332;
import irvine.oeis.a163.A163334;
import irvine.oeis.a163.A163335;
import irvine.oeis.a163.A163336;
import irvine.oeis.a163.A163337;
import irvine.oeis.a163.A163536;
import irvine.oeis.a163.A163537;
import irvine.oeis.a342.A342217;
import irvine.oeis.a342.A342218;
import junit.framework.TestCase;

/**
 * Tests of Peano permutations and chess moves on the Hilbert curve.
 * @author Gregory Morse
 */
public class CurveFollowthroughTest extends TestCase {

  public void testPeanoInverses() {
    final DirectSequence peano = new A163332();
    final Sequence[] walks = {new A163334(), new A163336()};
    final DirectSequence[] inverse = {DirectSequence.create(new A163335()), DirectSequence.create(new A163337())};
    for (int n = 0; n < 128; ++n) {
      assertEquals(Z.valueOf(n), peano.a(peano.a(n)));
      for (int k = 0; k < walks.length; ++k) {
        assertEquals(Z.valueOf(n), inverse[k].a(walks[k].next()));
      }
    }
  }

  public void testReflections() {
    final Sequence[] forward = {new A342217(), new A342218()};
    final DirectSequence[] inverse = {DirectSequence.create(new A342217()), DirectSequence.create(new A342218())};
    for (int n = 0; n < 243; ++n) {
      for (int k = 0; k < forward.length; ++k) {
        assertEquals(Z.valueOf(n), inverse[k].a(forward[k].next()));
      }
    }
  }

  public void testRelativeTurns() {
    final Sequence forward = new A163536();
    final Sequence reflected = new A163537();
    for (final int value : new int[] {0, 1, 1, 0, 2, 2, 0, 0, 0}) {
      assertEquals(Z.valueOf(value), forward.next());
      assertEquals(Z.valueOf(value == 0 ? 0 : 3 - value), reflected.next());
    }
  }

  private static void testGreedyPlacements(final boolean knights) {
    final int size = 1024;
    final int[] x = new int[size];
    final int[] y = new int[size];
    final int[] turns = new int[size];
    final int[] last = new int[knights ? 2 : 1];
    final Sequence xs = new A059252();
    final Sequence ys = new A059253();
    for (int k = 0; k < size; ++k) {
      x[k] = xs.next().intValueExact();
      y[k] = ys.next().intValueExact();
    }
    final HilbertChess chess = new HilbertChess(knights ? Lattices.KNIGHT : Lattices.Z2Q, knights);
    for (int turn = 1; turn <= 100; ++turn) {
      final int side = knights ? turn & 1 : 0;
      int candidate = 0;
      while (true) {
        boolean allowed = turns[candidate] == 0;
        for (int c = 0; allowed && c < size; ++c) {
          if (turns[c] != 0 && (!knights || ((turns[c] & 1) != side))) {
            final int dx = Math.abs(x[candidate] - x[c]);
            final int dy = Math.abs(y[candidate] - y[c]);
            allowed = knights ? dx * dy != 2 : Math.max(dx, dy) > 1;
          }
        }
        if (allowed) {
          break;
        }
        ++candidate;
      }
      assertEquals(candidate, chess.play());
      turns[candidate] = turn;
      last[side] = candidate;
    }
    final int check = knights ? Math.min(last[0], last[1]) : last[0];
    final HilbertChess lookup = new HilbertChess(knights ? Lattices.KNIGHT : Lattices.Z2Q, knights);
    for (int n = 0; n <= check; ++n) {
      assertEquals(turns[n], lookup.turnAt(n));
    }
  }

  public void testKings() {
    testGreedyPlacements(false);
  }

  public void testKnights() {
    testGreedyPlacements(true);
  }
}
