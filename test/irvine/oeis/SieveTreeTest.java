package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a250.A250469;
import irvine.oeis.a250.A250470;
import irvine.oeis.a252.A252753;
import irvine.oeis.a252.A252755;
import irvine.oeis.a253.A253556;
import irvine.oeis.a253.A253557;
import irvine.oeis.a268.A268674;
import irvine.oeis.a269.A269171;
import irvine.oeis.a269.A269172;
import junit.framework.TestCase;

/**
 * Tests for sieve-tree heap indexing and its associated permutations.
 * @author Gregory Morse
 */
public class SieveTreeTest extends TestCase {

  public void testRowShiftAndParent() {
    final EratosthenesFactorization model = new EratosthenesFactorization();
    final A250469 prior = new A250469();
    final SieveTree tree = new SieveTree(model::shift);
    for (long n = 1; n <= 2000; ++n) {
      final Z value = Z.valueOf(n);
      final Z next = prior.next();
      assertEquals(next, model.shift(value, 1));
      assertEquals(value, tree.parent(next));
      assertEquals(value, tree.parent(value.multiply2()));
    }
    // The full left inverse on even inputs is not the odd-part extension.
    assertEquals(Z.TEN, new A250470().a(42));
    assertEquals(Z.EIGHT, new A268674().a(42));
  }

  public void testHeapLabelsAndLevels() {
    final SieveTree tree = new SieveTree(new EratosthenesFactorization()::shift);
    final Z[] labels = new Z[512];
    labels[0] = Z.ONE;
    labels[1] = Z.TWO;
    final EratosthenesFactorization model = new EratosthenesFactorization();
    for (int k = 2; k < labels.length; ++k) {
      labels[k] = (k & 1) == 0 ? model.shift(labels[k / 2], 1) : labels[k / 2].multiply2();
    }
    final HeapLevelSequence sum = new HeapLevelSequence(new A252753(), Z.ZERO, Z::add);
    final HeapLevelSequence product = new HeapLevelSequence(new A252755(), Z.ONE, Z::multiply);
    final A253556 odds = new A253556();
    final A253557 evens = new A253557();
    assertEquals(Z.ONE, sum.next());
    assertEquals(Z.ONE, product.next());
    for (int lo = 1; lo < labels.length; lo *= 2) {
      Z total = Z.ZERO;
      Z prod = Z.ONE;
      for (int k = lo; k < 2 * lo; ++k) {
        final Z n = Z.valueOf(k);
        final Z value = labels[k];
        assertEquals(value, tree.label(n, false));
        assertEquals(n, tree.index(value, false));
        assertEquals(value, tree.label(tree.index(value, true), true));
        assertEquals(n.bitLength(), odds.a(value).add(evens.a(value)).intValueExact());
        total = total.add(value);
        prod = prod.multiply(value);
      }
      assertEquals(total, sum.next());
      assertEquals(prod, product.next());
    }
    assertEquals(Z.TWO, odds.a(5));
  }

  public void testCrossSieveInverses() {
    final A269171 toLudic = new A269171();
    final A269172 toEratosthenes = new A269172();
    for (long n = 1; n <= 1200; ++n) {
      final Z z = Z.valueOf(n);
      assertEquals(z, toLudic.a(toEratosthenes.a(z)));
      assertEquals(z, toEratosthenes.a(toLudic.a(z)));
    }
  }
}
