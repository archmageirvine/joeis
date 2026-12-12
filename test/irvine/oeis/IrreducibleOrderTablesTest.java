package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a165.A165921;
import irvine.oeis.a212.A212737;
import irvine.oeis.a213.A213224;
import junit.framework.TestCase;

/**
 * Direct enumeration tests of small orders and binary polynomial orbits.
 * @author Gregory Morse
 */
public class IrreducibleOrderTablesTest extends TestCase {

  private static int order(final int q, final int m) {
    if (m == 1) {
      return 1;
    }
    int e = 1;
    for (int value = q % m; value != 1; value = value * q % m) {
      ++e;
    }
    return e;
  }

  public void testOrderTables() {
    final A212737 all = new A212737();
    final A213224 minimum = new A213224();
    for (int column = 1; column <= 3; ++column) {
      final int q = new int[] {2, 3, 5}[column - 1];
      int rank = 0;
      int power = 1;
      for (int d = 1; d <= 4; ++d) {
        power *= q;
        int first = 0;
        for (int m = 1; m < power; ++m) {
          if ((power - 1) % m == 0 && order(q, m) == d) {
            if (first == 0) {
              first = m;
            }
            assertEquals(Z.valueOf(m), all.matrixElement(++rank, column));
          }
        }
        assertEquals(Z.valueOf(first), minimum.matrixElement(d, column));
      }
    }
  }

  private static Z reciprocal(final Z f) {
    Z result = Z.ZERO;
    for (int i = 0; i < f.bitLength(); ++i) {
      result = result.multiply2().add(f.testBit(i) ? 1 : 0);
    }
    return result;
  }

  private static int orbitSize(final Z initial) {
    final Set<Z> orbit = new HashSet<>();
    final Deque<Z> pending = new ArrayDeque<>();
    orbit.add(initial);
    pending.add(initial);
    while (!pending.isEmpty()) {
      final Z p = pending.remove();
      for (final Z next : new Z[] {reciprocal(p), BinaryPolynomial.substituteXPlusOne(p)}) {
        if (orbit.add(next)) {
          pending.add(next);
        }
      }
    }
    return orbit.size();
  }

  public void testFreeOrbits() {
    final A165921 seq = new A165921();
    for (int n = 2; n <= 8; ++n) {
      int free = 0;
      for (int k = (1 << n) + 1; k < (2 << n); k += 2) {
        final Z f = Z.valueOf(k);
        if (BinaryPolynomial.isIrreducible(f) && orbitSize(f) == 6) {
          ++free;
        }
      }
      assertEquals(Z.valueOf(free / 6), seq.next());
    }
  }
}
