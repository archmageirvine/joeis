package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.a130.A130571;
import irvine.oeis.a162.A162501;
import irvine.oeis.a248.A248024;
import irvine.oeis.a248.A248025;
import irvine.oeis.a249.A249278;
import irvine.oeis.a249.A249494;
import irvine.oeis.a331.A331879;
import irvine.oeis.a331.A331880;
import irvine.oeis.a375.A375755;
import irvine.oeis.a375.A375757;
import junit.framework.TestCase;

/**
 * Check the digit-class method against direct least-unused search.
 * @author Gregory Morse
 */
public class GreedyLeadingDigitSequenceTest extends TestCase {

  @FunctionalInterface
  private interface Rule {
    boolean permits(int index, int previous, int candidate);
  }

  private static int first(final int n) {
    return Integer.toString(n).charAt(0) - '0';
  }

  private static int lastNonzero(final int n) {
    int k = n;
    while (k % 10 == 0) {
      k /= 10;
    }
    return k % 10;
  }

  private static int digitRoot(final int n) {
    int k = n;
    while (k > 9) {
      k = Integer.toString(k).chars().map(d -> d - '0').sum();
    }
    return k;
  }

  private void check(final Sequence seq, final IntPredicate eligible, final Rule rule) {
    final Set<Integer> used = new HashSet<>();
    final int offset = seq.getOffset();
    int prev = -1;
    for (int i = offset; i < offset + 280; ++i) {
      int k = offset;
      while (used.contains(k) || !eligible.test(k) || !rule.permits(i, prev, k)) {
        ++k;
      }
      assertEquals("index " + i, Z.valueOf(k), seq.next());
      used.add(k);
      prev = k;
    }
  }

  public void testUnrestrictedEndings() {
    check(new A130571(), k -> true, (n, p, k) -> p < 0 || p % 10 != first(k));
    check(new A162501(), k -> true, (n, p, k) -> p < 0 || lastNonzero(p) == first(k));
    check(new A248024(), k -> true, (n, p, k) -> p < 0 || p % first(k) == 0);
    check(new A248025(), k -> true, (n, p, k) -> p < 0 || digitRoot(p) == first(k));
    final Rule parity = (n, p, k) -> p < 0 || p % 2 == first(k) % 2;
    check(new A249278(), k -> true, parity);
    check(new A249494(), k -> true, parity);
    check(new A375755(), k -> true, (n, p, k) -> p < 0 || first(p) != first(k));
    check(new A375757(), k -> true, (n, p, k) -> first(n) != first(k));
  }

  public void testRestrictedEndings() {
    check(new A331879(), k -> k % 10 != 9, (n, p, k) -> p < 0 || p % 10 < first(k));
    check(new A331880(), k -> k % 10 > 1, (n, p, k) -> p < 0 || p % 10 > first(k));
  }
}
