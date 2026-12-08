package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a360.A360519;
import irvine.oeis.a373.A373390;
import irvine.oeis.a373.A373880;
import junit.framework.TestCase;

/**
 * Direct checks of greedy divisibility rules.
 * @author Gregory Morse
 */
public class GreedyHistoryTest extends TestCase {

  public void testCoprimeToPrevious() {
    final A373390 seq = new A373390();
    final A373880 counts = new A373880();
    final List<Z> seen = new ArrayList<>();
    final Set<Z> used = new HashSet<>();
    for (int n = 1; n <= 300; ++n) {
      final Z term = seq.next();
      assertTrue(used.add(term));
      if (n <= 3) {
        assertEquals(Z.valueOf(n), term);
      } else {
        final Z last = seen.get(seen.size() - 1);
        assertTrue(last.gcd(term).isOne());
        assertTrue(seen.stream().anyMatch(v -> !v.gcd(term).isOne()));
        for (Z k = Z.TWO; k.compareTo(term) < 0; k = k.add(1)) {
          final Z candidate = k;
          if (!used.contains(k) && k.gcd(last).isOne()) {
            assertFalse(seen.stream().anyMatch(v -> !v.gcd(candidate).isOne()));
          }
        }
      }
      assertEquals(Z.valueOf(seen.stream().filter(v -> !v.gcd(term).isOne()).count()), counts.next());
      seen.add(term);
    }
  }

  private static boolean canContinue(final Z candidate, final Z previous) {
    // A prime of the candidate absent from the previous term can be paired
    // with an arbitrarily large fresh prime. Without one, no next move exists.
    for (final Z p : Jaguar.factor(candidate).toZArray()) {
      if (!previous.mod(p).isZero()) {
        return true;
      }
    }
    return false;
  }

  public void testCoprimeToPenultimate() {
    final A360519 seq = new A360519();
    final Set<Z> used = new HashSet<>();
    Z before = seq.next();
    Z last = seq.next();
    assertEquals(Z.ONE, before);
    assertEquals(Z.SIX, last);
    used.add(before);
    used.add(last);
    for (int n = 3; n <= 300; ++n) {
      Z k = Z.TWO;
      while (used.contains(k) || k.gcd(last).isOne() || !k.gcd(before).isOne()
        || !canContinue(k, last)) {
        k = k.add(1);
      }
      assertEquals(k, seq.next());
      used.add(k);
      before = last;
      last = k;
    }
  }
}
