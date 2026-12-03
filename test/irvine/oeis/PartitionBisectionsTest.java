package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a346.A346697;
import irvine.oeis.a346.A346698;
import irvine.oeis.a346.A346699;
import irvine.oeis.a346.A346700;
import irvine.oeis.a346.A346701;
import irvine.oeis.a346.A346702;
import irvine.oeis.a346.A346703;
import irvine.oeis.a346.A346704;
import irvine.oeis.a346.A346705;
import junit.framework.TestCase;

/**
 * Tests for alternating parts of partitions and compositions.
 * @author Gregory Morse
 */
public class PartitionBisectionsTest extends TestCase {

  public void testPrimeFactors() {
    final Sequence[] seq = {new A346697(), new A346698(), new A346699(), new A346700(),
      new A346701(), new A346703(), new A346704()};
    for (int n = 1; n <= 200; ++n) {
      final List<Integer> primes = new ArrayList<>();
      final List<Integer> indices = new ArrayList<>();
      int index = 0;
      int remaining = n;
      for (int p = 2; p <= n; ++p) {
        boolean prime = true;
        for (int d = 2; d * d <= p; ++d) {
          if (p % d == 0) {
            prime = false;
            break;
          }
        }
        if (prime) {
          ++index;
          while (remaining % p == 0) {
            remaining /= p;
            primes.add(p);
            indices.add(index);
          }
        }
      }
      int sumOdd = 0;
      int sumEven = 0;
      int productOdd = 1;
      int productEven = 1;
      int descendingOdd = 1;
      for (int k = 0; k < primes.size(); ++k) {
        if ((k & 1) == 0) {
          sumOdd += indices.get(k);
          productOdd *= primes.get(k);
          descendingOdd *= primes.get(primes.size() - 1 - k);
        } else {
          sumEven += indices.get(k);
          productEven *= primes.get(k);
        }
      }
      final boolean reverseSwaps = (primes.size() & 1) == 0;
      final int[] expected = {sumOdd, sumEven, reverseSwaps ? sumEven : sumOdd,
        reverseSwaps ? sumOdd : sumEven, descendingOdd, productOdd, productEven};
      for (int k = 0; k < seq.length; ++k) {
        assertEquals(Z.valueOf(expected[k]), seq[k].next());
      }
    }
  }

  public void testCompositions() {
    final Sequence odd = new A346702();
    final Sequence even = new A346705();
    assertEquals(Z.ZERO, odd.next());
    assertEquals(Z.ZERO, even.next());
    for (int n = 1; n <= 200; ++n) {
      final String[] parts = Integer.toBinaryString(n).split("(?=1)");
      final StringBuilder[] expected = {new StringBuilder("0"), new StringBuilder("0")};
      for (int k = 0; k < parts.length; ++k) {
        expected[k & 1].append(parts[k]);
      }
      assertEquals(Z.valueOf(Integer.parseInt(expected[0].toString(), 2)), odd.next());
      assertEquals(Z.valueOf(Integer.parseInt(expected[1].toString(), 2)), even.next());
    }
  }
}
