package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a091.A091732;
import irvine.oeis.a098.A098550;
import irvine.oeis.a181.A181391;
import irvine.oeis.a336.A336957;
import irvine.oeis.a377.A377091;
import junit.framework.TestCase;

/**
 * Independent tests of the exact greedy rules and the factorization formula.
 * @author Gregory Morse
 */
public class DependencyRootTest extends TestCase {

  private static final class SquareProbe extends A377091 {
    boolean tied() {
      return isTie();
    }
  }

  private static int gcd(final int a, final int b) {
    return b == 0 ? a : gcd(b, a % b);
  }

  private static boolean newPrime(final int k, final int previous) {
    for (int p = 2; p <= k; ++p) {
      if (k % p == 0 && previous % p != 0 && Z.valueOf(p).isProbablePrime()) {
        return true;
      }
    }
    return false;
  }

  private static void checkDivisibility(final Sequence seq, final boolean reverse) {
    final Set<Integer> used = new HashSet<>();
    int previous = 0;
    int penultimate = 0;
    for (int n = 1; n <= 220; ++n) {
      int value = n <= (reverse ? 2 : 3) ? n : 1;
      if (n > (reverse ? 2 : 3)) {
        while (used.contains(value) || gcd(value, reverse ? previous : penultimate) == 1
          || gcd(value, reverse ? penultimate : previous) != 1 || reverse && !newPrime(value, previous)) {
          ++value;
        }
      }
      assertEquals(Z.valueOf(value), seq.next());
      used.add(value);
      penultimate = previous;
      previous = value;
    }
  }

  public void testDivisibility() {
    checkDivisibility(new A098550(), false);
    checkDivisibility(new A336957(), true);
  }

  public void testPreviousOccurrence() {
    final Sequence seq = new A181391();
    int value = 0;
    final List<Integer> seen = new ArrayList<>();
    for (int n = 0; n < 800; ++n) {
      assertEquals(Z.valueOf(value), seq.next());
      final int previous = seen.lastIndexOf(value);
      seen.add(value);
      value = previous < 0 ? 0 : n - previous;
    }
  }

  private static boolean permitted(final Set<Integer> used, final int previous, final int candidate) {
    final int d = Math.abs(previous - candidate);
    final int root = (int) Math.sqrt(d);
    return !used.contains(candidate) && root * root == d;
  }

  public void testSquareSteps() {
    final SquareProbe seq = new SquareProbe();
    final Set<Integer> used = new HashSet<>();
    used.add(0);
    assertEquals(Z.ZERO, seq.next());
    assertFalse(seq.tied());
    int previous = 0;
    for (int n = 0; n < 800; ++n) {
      for (int m = 1; ; ++m) {
        if (permitted(used, previous, m) || permitted(used, previous, -m)) {
          final boolean tie = permitted(used, previous, m) && permitted(used, previous, -m);
          previous = permitted(used, previous, m) ? m : -m;
          used.add(previous);
          assertEquals(Z.valueOf(previous), seq.next());
          assertEquals(tie, seq.tied());
          break;
        }
      }
    }
  }

  public void testInfinitaryTotient() {
    final A091732 seq = new A091732();
    for (int n = 1; n <= 400; ++n) {
      // Remove each Fermi-Dirac prime divisor exactly once, in increasing order.
      int left = n;
      long result = 1;
      for (int p = 2; p <= n; ++p) {
        if (Z.valueOf(p).isProbablePrime()) {
          final List<Integer> powers = new ArrayList<>();
          for (long q = p; q <= n; q *= q) {
            powers.add((int) q);
          }
          for (int k = powers.size() - 1; k >= 0; --k) {
            final int q = powers.get(k);
            if (left % q == 0) {
              left /= q;
              result *= q - 1;
            }
          }
        }
      }
      assertEquals(Z.valueOf(result), seq.next());
    }
  }
}
