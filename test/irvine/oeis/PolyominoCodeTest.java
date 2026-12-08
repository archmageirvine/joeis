package irvine.oeis;

import irvine.math.lattice.Animal;
import irvine.math.lattice.Canons;
import irvine.math.lattice.Hunter;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.PolyominoCode;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a246.A246521;
import irvine.oeis.a246.A246533;
import junit.framework.TestCase;

/**
 * Independent enumeration and mass checks for polyomino coding and growth.
 * @author Gregory Morse
 */
public class PolyominoCodeTest extends TestCase {

  public void testCodes() {
    final Hunter fixed = new Hunter(Lattices.Z2, true);
    final Hunter free = new Hunter(Lattices.Z2, true);
    free.setKeeper((animal, forbidden) -> {
      if (Canons.Z2_FREE.isFreeCanonical(animal)) {
        free.increment(1);
      }
    });
    final Sequence fixedCodes = new A246533();
    final Sequence freeCodes = new A246521();
    assertEquals(Z.ZERO, fixedCodes.next());
    assertEquals(Z.ZERO, freeCodes.next());
    for (int n = 1; n <= 6; ++n) {
      long orbitSum = 0;
      Z previous = Z.ZERO;
      for (long k = free.count(n); k > 0; --k) {
        final Z code = freeCodes.next();
        assertTrue(code.compareTo(previous) > 0);
        assertEquals(n, code.bitCount());
        final Animal animal = PolyominoCode.decode(code);
        assertEquals(code, PolyominoCode.fixed(animal));
        assertEquals(code, PolyominoCode.canonical(animal, false).code());
        orbitSum += PolyominoCode.orientations(animal).size();
        previous = code;
      }
      assertEquals(fixed.count(n), orbitSum);
      previous = Z.ZERO;
      for (long k = orbitSum; k > 0; --k) {
        final Z code = fixedCodes.next();
        assertEquals(n, code.bitCount());
        assertTrue(code.compareTo(previous) > 0);
        previous = code;
      }
    }
    assertEquals(7, freeCodes.next().bitCount());
    assertEquals(7, fixedCodes.next().bitCount());
  }

  public void testMass() {
    final Hunter free = new Hunter(Lattices.Z2, true);
    free.setKeeper((animal, forbidden) -> {
      if (Canons.Z2_FREE.isFreeCanonical(animal)) {
        free.increment(1);
      }
    });
    for (final PolyominoGrowthSequence.Model model : PolyominoGrowthSequence.Model.values()) {
      final PolyominoGrowthSequence probabilities = new PolyominoGrowthSequence(model, false, true);
      for (int n = 1; n <= 6; ++n) {
        Q sum = Q.ZERO;
        for (long k = free.count(n); k > 0; --k) {
          final Q p = probabilities.nextQ();
          assertTrue(p.compareTo(Q.ZERO) > 0);
          sum = sum.add(p);
        }
        assertEquals(Q.ONE, sum);
      }
    }
  }
}
