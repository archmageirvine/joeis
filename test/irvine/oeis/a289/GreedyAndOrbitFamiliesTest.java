package irvine.oeis.a289;

import java.util.BitSet;
import java.util.List;

import irvine.math.OddResidueOrbit;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a091.A091023;
import irvine.oeis.a091.A091263;
import irvine.oeis.a280.A280985;
import irvine.oeis.a283.A283312;
import irvine.oeis.a338.A338362;
import junit.framework.TestCase;

/**
 * Independent checks of permutation rules, modular orders and unit group factors.
 * @author Gregory Morse
 */
public class GreedyAndOrbitFamiliesTest extends TestCase {

  public void testPrimaryDecomposition() {
    for (int n = 1; n <= 45; ++n) {
      final List<Z> orders = A289625.invariantFactors(n);
      final Z modulus = Z.valueOf(n);
      for (int k = 1; k <= n; ++k) {
        long count = 0;
        for (int x = 0; x < n; ++x) {
          if (Functions.GCD.i(x, n) == 1 && Z.valueOf(x).modPow(Z.valueOf(k), modulus).equals(Z.ONE.mod(modulus))) {
            ++count;
          }
        }
        long predicted = 1;
        for (final Z order : orders) {
          predicted *= Functions.GCD.l(order.longValueExact(), k);
        }
        assertEquals(count, predicted);
      }
    }
  }

  public void testOddResidueOrbit() {
    for (int n = 1; n <= 200; ++n) {
      final int modulus = 2 * n + 1;
      final OddResidueOrbit orbit = new OddResidueOrbit(n);
      int exponentSum = 0;
      do {
        exponentSum += orbit.advance();
      } while (orbit.value() != 1);
      int residue = 1;
      int order = 0;
      do {
        residue = 2 * residue % modulus;
        ++order;
      } while (residue != 1);
      assertEquals(order, exponentSum);
    }
  }

  public void testGreedyCoprimeRuns() {
    final A280985 seq = new A280985();
    final BitSet used = new BitSet();
    int previous = 0;
    boolean requireCommonFactor = false;
    for (int n = 1; n <= 1500; ++n) {
      int k = used.nextClearBit(1);
      while (requireCommonFactor && Functions.GCD.i(previous, k) == 1) {
        k = used.nextClearBit(k + 1);
      }
      assertEquals(k, seq.next().intValueExact());
      used.set(k);
      requireCommonFactor = n > 1 && Functions.GCD.i(previous, k) == 1;
      previous = k;
    }
  }

  public void testInverses() {
    final A091023 forward = new A091023();
    final A091263 reverse = new A091263();
    final A283312 primeDouble = new A283312();
    final A338362 inverse = new A338362();
    final int[] a = new int[501];
    final int[] b = new int[a.length];
    for (int i = 1; i < a.length; ++i) {
      a[i] = forward.next().intValueExact();
      b[i] = primeDouble.next().intValueExact();
    }
    for (int i = 1; i < a.length; ++i) {
      final int r = reverse.next().intValueExact();
      if (r < a.length) {
        assertEquals(i, a[r]);
      }
      final int s = inverse.next().intValueExact();
      if (s < b.length) {
        assertEquals(i, b[s]);
      }
    }
  }
}
