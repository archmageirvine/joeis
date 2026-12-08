package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a119.A119842;
import junit.framework.TestCase;

/**
 * Compare the order-ideal count with literal divisor orders.
 * @author Gregory Morse
 */
public class AlternatingDivisorLatticeTest extends TestCase {

  private int omega(final int value) {
    int n = value;
    int count = 0;
    for (int p = 2; p <= n; ++p) {
      while (n % p == 0) {
        n /= p;
        ++count;
      }
    }
    return count;
  }

  private long count(final List<Integer> remaining, final int parity) {
    if (remaining.isEmpty()) {
      return 1;
    }
    long count = 0;
    for (final int d : remaining) {
      if ((omega(d) & 1) == parity && remaining.stream().noneMatch(k -> k != d && d % k == 0)) {
        final List<Integer> next = new ArrayList<>(remaining);
        next.remove(Integer.valueOf(d));
        count += count(next, parity ^ 1);
      }
    }
    return count;
  }

  public void testDivisorLattices() {
    final Sequence seq = new A119842();
    for (int n = 1; n <= 120; ++n) {
      final List<Integer> divisors = new ArrayList<>();
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          divisors.add(d);
        }
      }
      assertEquals("n=" + n, Z.valueOf(count(divisors, 0)), seq.next());
    }
  }
}
