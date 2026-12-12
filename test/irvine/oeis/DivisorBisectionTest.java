package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DivisorBisection.Kind;
import junit.framework.TestCase;

/**
 * Check equal-sum partitions using explicit subsets of small divisor sets.
 * @author Gregory Morse
 */
public class DivisorBisectionTest extends TestCase {

  private static List<Integer> divisors(final int n, final Kind kind) {
    final List<Integer> values = new ArrayList<>();
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final boolean unitary = Functions.GCD.i(d, n / d) == 1;
        if (kind == Kind.ORDINARY || kind == Kind.PROPER && d < n || kind == Kind.UNITARY && unitary
            || kind == Kind.UNITARY_PROPER && unitary && d < n || kind == Kind.NONUNITARY && !unitary) {
          values.add(d);
        }
      }
    }
    return values;
  }

  public void testCounts() {
    for (final Kind kind : new Kind[] {Kind.ORDINARY, Kind.PROPER, Kind.UNITARY, Kind.UNITARY_PROPER, Kind.NONUNITARY}) {
      for (int n = 1; n <= 120; ++n) {
        final List<Integer> values = divisors(n, kind);
        final int total = values.stream().mapToInt(Integer::intValue).sum();
        final int size = values.size();
        int count = 0;
        boolean equalSize = false;
        for (int mask = 1; mask < 1 << size; mask += 2) {
          int sum = 0;
          for (int j = 0; j < size; ++j) {
            if ((mask & (1 << j)) != 0) {
              sum += values.get(j);
            }
          }
          if (2 * sum == total) {
            ++count;
            equalSize |= 2 * Integer.bitCount(mask) == size;
          }
        }
        assertEquals(Z.valueOf(count), DivisorBisection.count(n, kind));
        assertEquals(count == 1, DivisorBisection.unique(n, kind));
        assertEquals(count > 0, DivisorBisection.exists(n, kind, false));
        assertEquals(equalSize, DivisorBisection.exists(n, kind, true));
      }
    }
  }

  public void testDenseCount() {
    final int n = 55440;
    final List<Integer> values = divisors(n, Kind.NONUNITARY);
    final int total = values.stream().mapToInt(Integer::intValue).sum();
    assertEquals(0, total & 1);
    // Anchor the *smallest* divisor, then count using the JDK integers.
    final int target = total / 2 - values.remove(0);
    final BigInteger[] dp = new BigInteger[target + 1];
    Arrays.fill(dp, BigInteger.ZERO);
    dp[0] = BigInteger.ONE;
    for (final int d : values) {
      for (int k = target; k >= d; --k) {
        dp[k] = dp[k].add(dp[k - d]);
      }
    }
    assertEquals(dp[target].toString(), DivisorBisection.count(n, Kind.NONUNITARY).toString());
    assertEquals(dp[target].signum() > 0, DivisorBisection.exists(n, Kind.NONUNITARY, false));
    assertEquals(dp[target].equals(BigInteger.ONE), DivisorBisection.unique(n, Kind.NONUNITARY));
  }

  public void testCoreExpansion() {
    final DivisorBisection.CoreMultiples seq = new DivisorBisection.CoreMultiples(Kind.COREFUL);
    for (int n = 1; n <= 2000; ++n) {
      if (DivisorBisection.exists(n, Kind.COREFUL, false)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(2000)) > 0);
  }

  public void testRepeatedOne() {
    for (int n = 1; n <= 100; ++n) {
      final List<Integer> values = divisors(n, Kind.ORDINARY);
      values.add(0, 1);
      final int total = values.stream().mapToInt(Integer::intValue).sum();
      int labelled = 0;
      int unlabelled = 0;
      for (int mask = 1 << values.size() - 1; mask < 1 << values.size(); ++mask) {
        int sum = 0;
        for (int j = 0; j < values.size(); ++j) {
          if ((mask & (1 << j)) != 0) {
            sum += values.get(j);
          }
        }
        if (2 * sum == total) {
          ++labelled;
          if ((mask & 3) != 2 || n == 1) {
            ++unlabelled;
          }
        }
      }
      assertEquals(Z.valueOf(labelled), DivisorBisection.withExtraOne(n, true));
      assertEquals(Z.valueOf(unlabelled), DivisorBisection.withExtraOne(n, false));
    }
  }
}
