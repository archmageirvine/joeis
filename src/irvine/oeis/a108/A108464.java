package irvine.oeis.a108;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108464 a(n) = A057567(A025487(n)).
 * @author Gregory Morse
 */
public class A108464 extends SimpleTransformSequence {

  private static void add(final Z[] counts, final int[] radices, final int[] strides, final int[] factor,
                          final int i, final int index, final int weight) {
    if (i < 0) {
      counts[index] = counts[index].add(counts[index - weight]);
    } else {
      for (int d = factor[i]; d < radices[i]; ++d) {
        add(counts, radices, strides, factor, i - 1, index + d * strides[i], weight);
      }
    }
  }

  private static Z count(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int[] radices = new int[primes.length];
    final int[] strides = new int[primes.length];
    int size = 1;
    for (int i = 0; i < primes.length; ++i) {
      strides[i] = size;
      radices[i] = fs.getExponent(primes[i]) + 1;
      size = Math.multiplyExact(size, radices[i]);
    }
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final int[] factor = new int[primes.length];
    for (int weight = 1; weight < size; ++weight) {
      for (int i = 0; i < factor.length; ++i) {
        factor[i] = weight / strides[i] % radices[i];
      }
      // Use this divisor as a factor zero or more times. Coordinates
      // count prime exponents; no radix carry is permitted.
      add(counts, radices, strides, factor, factor.length - 1, 0, weight);
    }
    Z total = Z.ZERO;
    for (final Z c : counts) {
      total = total.add(c);
    }
    return total;
  }

  /** Construct the sequence. */
  public A108464() {
    super(1, new A025487(), A108464::count);
  }
}
