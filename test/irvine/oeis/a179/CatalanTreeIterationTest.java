package irvine.oeis.a179;

import irvine.lisp.SExpression;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.CatalanTreeIteration;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.Sequence;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057117;
import irvine.oeis.a057.A057548;
import irvine.oeis.a122.A122227;
import irvine.oeis.a122.A122237;
import junit.framework.TestCase;

/**
 * Tests Dyck ranks, tree heights, and encoded orbits against stock implementations.
 * @author Gregory Morse
 */
public class CatalanTreeIterationTest extends TestCase {

  private static int binaryHeight(final SExpression s) {
    return s.isPair() ? 1 + Math.max(binaryHeight(s.car()), binaryHeight(s.cdr())) : 0;
  }

  private static int orderedHeight(final SExpression s) {
    int height = 0;
    for (final SExpression child : s) {
      height = Math.max(height, 1 + orderedHeight(child));
    }
    return height;
  }

  public void testRanksAndHeights() {
    final Sequence trees = new A014486();
    for (int n = 0; n < 2056; ++n) {
      final Z tree = trees.next();
      final Z index = Z.valueOf(n);
      final SExpression s = SExpression.binexp2pars(tree);
      assertEquals(tree, CatalanTreeRanks.unrank(index));
      assertEquals(index, CatalanTreeRanks.rank(tree));
      assertEquals(Z.valueOf(binaryHeight(s)), CatalanTreeHeight.binary(tree));
      assertEquals(Z.valueOf(orderedHeight(s)), CatalanTreeHeight.ordered(tree));
    }
    final Z rank = Z.ONE.shiftLeft(1024);
    assertEquals(rank, CatalanTreeRanks.rank(CatalanTreeRanks.unrank(rank)));
  }

  public void testOrbitStep() {
    final Z[] stems = new Z[256];
    final Sequence stemRanks = new A057548();
    for (int k = 0; k < stems.length; ++k) {
      stems[k] = stemRanks.next();
    }
    final Sequence bfs = new A057117();
    final Sequence applyBfs = new A122227();
    final Sequence applyPreorder = new A122237();
    final Sequence trees = new A014486();
    for (int k = 0; k < 100; ++k) {
      final Z expected = stems[bfs.next().intValueExact()];
      assertEquals(expected, applyBfs.next());
      assertEquals(expected, CatalanTreeRanks.rank(CatalanTreeIteration.breadthFirst(trees.next())));
      final Sequence orbit = new CatalanTreeIteration(0, k, CatalanTreeIteration.Mode.REFLECTED_PREORDER);
      orbit.next();
      assertEquals(applyPreorder.next(), Functions.GLOBAL_CATALAN_RANK.z(orbit.next()));
    }
  }
}
