package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a000.A000009;
import irvine.oeis.a092.A092976;
import irvine.oeis.a102.A102627;
import irvine.oeis.a224.A224326;
import irvine.oeis.a320.A320638;
import junit.framework.TestCase;

/**
 * Tests for restricted partition counts.
 * @author Gregory Morse
 */
public class PartDivisorPartitionsTest extends TestCase {

  private void partitions(final List<int[]> output, final int[] parts, final int length, final int left, final int minimum) {
    if (left == 0) {
      output.add(Arrays.copyOf(parts, length));
    } else {
      for (int p = minimum; p <= left; ++p) {
        parts[length] = p;
        partitions(output, parts, length + 1, left - p, p);
      }
    }
  }

  public void testLiteralPartitions() {
    final Sequence divisor = new PartDivisorPartitions(0, (n, d) -> true, PartDivisorPartitions.Multiplicity.UNRESTRICTED);
    final Sequence distinct = new PartDivisorPartitions(0, (n, d) -> true, PartDivisorPartitions.Multiplicity.DISTINCT);
    final Sequence repeated = new PartDivisorPartitions(0, (n, d) -> true, PartDivisorPartitions.Multiplicity.REPEATED);
    final Sequence singleOne = new PartDivisorPartitions(0, (n, d) -> true, PartDivisorPartitions.Multiplicity.SINGLE_ONE);
    final Sequence nondivisor = new NondivisorPartPartitions(d -> true, true, new A000009());
    final Sequence endpoint = new PartitionEndpointProduct(0, PartitionEndpointProduct.Relation.AT_MOST);
    final Sequence product = new A092976();
    final Sequence length = new A102627();
    final Sequence triangle = new A320638();
    for (int n = 0; n <= 24; ++n) {
      final List<int[]> list = new ArrayList<>();
      partitions(list, new int[n], 0, n, 1);
      final Set<Z> products = new HashSet<>();
      final int[] lengths = new int[n + 1];
      int numDivisor = 0;
      int numDistinct = 0;
      int numRepeated = 0;
      int numSingleOne = 0;
      int numNondivisor = 0;
      int numEndpoint = 0;
      int numLength = 0;
      for (final int[] parts : list) {
        final int[] frequency = new int[n + 1];
        Z prod = Z.ONE;
        boolean allDivisors = true;
        boolean noDivisors = true;
        for (final int p : parts) {
          ++frequency[p];
          allDivisors &= n % p == 0;
          noDivisors &= n % p != 0;
          prod = prod.multiply(p);
        }
        final boolean allDistinct = Arrays.stream(frequency).allMatch(f -> f <= 1);
        if (allDivisors) {
          ++numDivisor;
          ++lengths[parts.length];
          products.add(prod);
          if (allDistinct) {
            ++numDistinct;
          }
          if (Arrays.stream(frequency).noneMatch(f -> f == 1)) {
            ++numRepeated;
          }
          if (n == 0 || frequency[1] <= 1) {
            ++numSingleOne;
          }
        }
        if (noDivisors && allDistinct) {
          ++numNondivisor;
        }
        if (parts.length >= 2 && parts[0] * parts[parts.length - 1] <= n) {
          ++numEndpoint;
        }
        if (parts.length > 0 && n % parts.length == 0 && allDistinct) {
          ++numLength;
        }
      }
      assertEquals(Z.valueOf(numDivisor), divisor.next());
      assertEquals(Z.valueOf(numDistinct), distinct.next());
      assertEquals(Z.valueOf(numRepeated), repeated.next());
      assertEquals(Z.valueOf(numSingleOne), singleOne.next());
      assertEquals(Z.valueOf(numNondivisor), nondivisor.next());
      assertEquals(Z.valueOf(numEndpoint), endpoint.next());
      assertEquals(Z.valueOf(products.size()), product.next());
      if (n > 0) {
        assertEquals(Z.valueOf(numLength), length.next());
      }
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(lengths[k]), triangle.next());
      }
    }
  }

  public void testDistinctTriangularNumbers() {
    final Sequence seq = new A224326();
    for (int n = 0; n < 128; ++n) {
      int count = 0;
      for (int c = 2; c * (c + 1) / 2 <= n; ++c) {
        for (int b = 1; b < c; ++b) {
          for (int a = 0; a < b; ++a) {
            if (a * (a + 1) / 2 + b * (b + 1) / 2 + c * (c + 1) / 2 == n) {
              ++count;
            }
          }
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
