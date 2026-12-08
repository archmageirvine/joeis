package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a180.A180719;
import irvine.oeis.a192.A192721;
import irvine.oeis.transform.LogDerivativeTransform;

import junit.framework.TestCase;

/**
 * Independent checks of bounded and partition multinomial coefficients.
 * @author Gregory Morse
 */
public class MultinomialCoefficientFamiliesTest extends TestCase {

  private Z literal(final int lo, final int hi, final int left, final int sum, final Z denominator, final boolean signed) {
    if (left == 0) {
      final Z value = Functions.FACTORIAL.z(sum).divide(denominator);
      return signed && (sum & 1) != 0 ? value.negate() : value;
    }
    Z total = Z.ZERO;
    for (int j = lo; j <= hi; ++j) {
      total = total.add(literal(lo, hi, left - 1, sum + j, denominator.multiply(Functions.FACTORIAL.z(j)), signed));
    }
    return total;
  }

  public void testBoundedCounts() {
    for (int lo = 0; lo <= 1; ++lo) {
      for (final boolean signed : new boolean[] {false, true}) {
        final BoundedMultinomialSums ordered = new BoundedMultinomialSums(lo, signed, false);
        final BoundedMultinomialSums unordered = new BoundedMultinomialSums(1, signed, true);
        for (int hi = 0; hi <= 5; ++hi) {
          for (int k = 0; k <= 4; ++k) {
            final Z expected = literal(lo, hi, k, 0, Z.ONE, signed);
            assertEquals(expected, ordered.sum(hi, k));
            assertEquals(expected, ordered.single(hi, k));
            if (lo == 1) {
              assertEquals(expected.divide(Functions.FACTORIAL.z(k)), unordered.sum(hi, k));
            }
          }
          assertEquals(literal(lo, hi, 1, 0, Z.ONE, signed), ordered.sum(hi, 1));
        }
      }
    }
  }

  public void testPartitionPowers() {
    final PartitionMultinomialPowers sums = new PartitionMultinomialPowers();
    for (int n = 1; n <= 14; ++n) {
      for (int power = 0; power <= 4; ++power) {
        final IntegerPartition partitions = new IntegerPartition(n);
        final Z factorial = Functions.FACTORIAL.z(n);
        Z total = Z.ZERO;
        int[] part;
        while ((part = partitions.next()) != null) {
          Z product = Z.ONE;
          for (final int value : part) {
            product = product.multiply(Functions.FACTORIAL.z(value));
          }
          total = total.add(factorial.divide(product).pow(power));
        }
        assertEquals(total, sums.value(n, power));
      }
    }
  }

  public void testLogDerivative() {
    final Sequence series = new LogDerivativeTransform(new LambdaSequence(n -> Z.THREE.pow(n + 1).multiply2()));
    for (int n = 0; n <= 30; ++n) {
      assertEquals(Z.THREE.pow(n).multiply(n + 1), series.next());
    }
  }

  public void testBinomialSquareDerivative() {
    final Sequence seq = new A180719();
    for (int n = 1; n <= 30; ++n) {
      Z total = Z.ZERO;
      for (int j = (n + 2) / 3; j <= n; ++j) {
        final int k = n - j;
        Z product = Z.ZERO;
        for (int t = Math.max(0, k - j); t <= Math.min(j, k); ++t) {
          product = product.add(Binomial.binomial(j, t).multiply(Binomial.binomial(j, k - t)).square());
        }
        total = total.add(product.multiply(n).divide(j));
      }
      assertEquals(total, seq.next());
    }
  }

  private void descentMasks(final int n, final int used, final int previous, final int descents, final int[] histogram) {
    final int i = Integer.bitCount(used);
    if (i == n) {
      ++histogram[descents];
    } else {
      for (int j = 0; j < n; ++j) {
        if ((used & (1 << j)) == 0) {
          descentMasks(n, used | (1 << j), j, descents | (previous > j ? 1 << (i - 1) : 0), histogram);
        }
      }
    }
  }

  public void testCommonDescents() {
    final Sequence seq = new A192721();
    for (int n = 1; n <= 6; ++n) {
      final int[] histogram = new int[1 << (n - 1)];
      descentMasks(n, 0, -1, 0, histogram);
      final int[] expected = new int[n];
      for (int i = 0; i < histogram.length; ++i) {
        for (int j = 0; j < histogram.length; ++j) {
          expected[Integer.bitCount(i & j)] += histogram[i] * histogram[j];
        }
      }
      for (final int value : expected) {
        assertEquals(Z.valueOf(value), seq.next());
      }
    }
  }
}
